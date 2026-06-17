import java.time.LocalDate;

public class Loan {
    private Member member;
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;

    public Loan(Member member, Book book, LocalDate borrowDate, LocalDate dueDate) {
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Member getMember() { return member; }
    public Book getBook() { return book; }

    @Override
    public String toString() {
        return "Loan{book=" + book.getTitle() +
                ", member=" + member.getName() +
                ", borrowDate=" + borrowDate +
                ", dueDate=" + dueDate + "}";
    }
}