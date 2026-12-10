import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Member {
    private final String memberId;
    private final String name;
    private final String email;
    private final List<String> borrowedBookIds;

    public Member(String memberId, String name, String email) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.borrowedBookIds = new ArrayList<>();
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<String> getBorrowedBookIds() {
        return Collections.unmodifiableList(borrowedBookIds);
    }

    public void addBorrowedBook(String bookId) {
        borrowedBookIds.add(bookId);
    }

    public boolean removeBorrowedBook(String bookId) {
        return borrowedBookIds.remove(bookId);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) — Borrowed books: %d",
                memberId, name, email, borrowedBookIds.size());
    }
}
