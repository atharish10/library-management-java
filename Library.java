import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Library {
    private static final int DEFAULT_LOAN_DAYS = 14;

    private final Map<String, Book> books = new LinkedHashMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();
    private final List<BorrowRecord> borrowRecords = new ArrayList<>();
    private int recordCounter = 1;

    public void addBook(Book book) {
        if (books.containsKey(book.getId())) {
            throw new IllegalArgumentException("Book ID already exists: " + book.getId());
        }
        books.put(book.getId(), book);
    }

    public void registerMember(Member member) {
        if (members.containsKey(member.getMemberId())) {
            throw new IllegalArgumentException("Member ID already exists: " + member.getMemberId());
        }
        members.put(member.getMemberId(), member);
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public List<Member> getAllMembers() {
        return new ArrayList<>(members.values());
    }

    public List<Book> searchBooks(String query) {
        String normalized = query.toLowerCase(Locale.ROOT).trim();
        List<Book> results = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase(Locale.ROOT).contains(normalized)
                    || book.getAuthor().toLowerCase(Locale.ROOT).contains(normalized)
                    || book.getIsbn().toLowerCase(Locale.ROOT).contains(normalized)) {
                results.add(book);
            }
        }
        return results;
    }

    public BorrowRecord borrowBook(String memberId, String bookId) {
        Member member = members.get(memberId);
        if (member == null) {
            throw new IllegalArgumentException("Member not found: " + memberId);
        }
        Book book = books.get(bookId);
        if (book == null) {
            throw new IllegalArgumentException("Book not found: " + bookId);
        }
        if (!book.borrowCopy()) {
            throw new IllegalStateException("No copies currently available for: " + book.getTitle());
        }

        member.addBorrowedBook(bookId);
        String recordId = String.format("REC-%04d", recordCounter++);
        BorrowRecord record = new BorrowRecord(recordId, bookId, memberId, LocalDate.now(), DEFAULT_LOAN_DAYS);
        borrowRecords.add(record);
        return record;
    }

    public BorrowRecord returnBook(String memberId, String bookId) {
        Member member = members.get(memberId);
        if (member == null) {
            throw new IllegalArgumentException("Member not found: " + memberId);
        }
        Book book = books.get(bookId);
        if (book == null) {
            throw new IllegalArgumentException("Book not found: " + bookId);
        }
        if (!member.removeBorrowedBook(bookId)) {
            throw new IllegalStateException("Member " + memberId + " does not have book " + bookId + " checked out.");
        }

        book.returnCopy();
        for (BorrowRecord record : borrowRecords) {
            if (!record.isReturned()
                    && record.getMemberId().equals(memberId)
                    && record.getBookId().equals(bookId)) {
                record.markReturned(LocalDate.now());
                return record;
            }
        }
        return null;
    }

    public List<BorrowRecord> getRecordsForMember(String memberId) {
        List<BorrowRecord> results = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            if (record.getMemberId().equals(memberId)) {
                results.add(record);
            }
        }
        return results;
    }

    public void seedSampleData() {
        addBook(new Book("B001", "Effective Java", "Joshua Bloch", "978-0134685991", 3));
        addBook(new Book("B002", "Clean Code", "Robert C. Martin", "978-0132350884", 2));
        addBook(new Book("B003", "Design Patterns", "Erich Gamma et al.", "978-0201633610", 2));

        registerMember(new Member("M001", "Aarav Sharma", "aarav@example.com"));
        registerMember(new Member("M002", "Priya Nair", "priya@example.com"));
    }
}
