import java.util.ArrayList;
public class Library {
    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Member> members = new ArrayList<>();
    public void addBook(Book book) {
        books.add(book);
    }
    public void registerMember(Member member) {
        members.add(member);
    }
    public void lendBook(String memberId, String isbn) {
        for(Book b : books) {
            if(b.getIsbn().equals(isbn)) {

                if(b.isAvailable()) {
                    b.setAvailable(false);
                    System.out.println("Book lent successfully");
                }
                else {
                    System.out.println("Book is already borrowed");
                }
                return;
        } }
        System.out.println("Book not found");
    }
    public void returnBook(String isbn) {
        for(Book b : books) {
            if(b.getIsbn().equals(isbn)) {
                b.setAvailable(true);
                System.out.println("Book returned");
                return;
                    }        }
        System.out.println("Book not found");
    }
    public void printLibrary() {
        for(Book b : books) {
            System.out.println(b);
        }} }