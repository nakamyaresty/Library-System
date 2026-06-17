public class LibraryDemo {
    public static void main(String[] args) {
       Library lib =new Library();
  // Books
        Book b1 = new Book("001", "Java Basics", "James");
        Book b2 = new Book("002", "OOP Concepts", "John");
        Book b3 = new Book("003", "Database Systems", "Mary");
        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);
        // Members
        Member m1 = new Member("M01", "Alice");
        Member m2 = new Member("M02", "Bob");
        lib.registerMember(m1);
        lib.registerMember(m2);
        System.out.println("=== BEFORE ===");
        lib.printLibrary();
        // Lending
        lib.lendBook("M01", "001");
        lib.lendBook("M02", "001"); // should be rejected
        lib.lendBook("M02", "002");
        System.out.println("\n=== AFTER LENDING ===");
        lib.printLibrary();
        // Return
        lib.returnBook("001");
        System.out.println("\n=== AFTER RETURN ===");
        lib.printLibrary();
    }
}