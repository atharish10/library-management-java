import java.time.LocalDate;

public class BorrowRecord {
    private final String recordId;
    private final String bookId;
    private final String memberId;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;

    public BorrowRecord(String recordId, String bookId, String memberId, LocalDate borrowDate, int loanDays) {
        this.recordId = recordId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.borrowDate = borrowDate;
        this.dueDate = borrowDate.plusDays(loanDays);
        this.returnDate = null;
    }

    public String getRecordId() {
        return recordId;
    }

    public String getBookId() {
        return bookId;
    }

    public String getMemberId() {
        return memberId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public void markReturned(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    @Override
    public String toString() {
        String status = isReturned() ? "Returned on " + returnDate : "Due " + dueDate;
        return String.format("[%s] Book: %s | Member: %s | Borrowed: %s | %s",
                recordId, bookId, memberId, borrowDate, status);
    }
}
