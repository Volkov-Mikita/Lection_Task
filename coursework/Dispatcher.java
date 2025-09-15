package coursework;
import java.io.*;
import java.util.*;


public class Dispatcher {
    public static void main(String[] args) {

        Library library = new Library();
        User oleg = new User("Oleg");
        Librarian librarian = new Librarian("Pot");

        librarian.registerBook(new Book("Hamlet", "John", 1980),library);
        librarian.registerBook(new Book("Harry","Ben",2000),library);

        library.showBooks();

        Book hamlet = library.getBooks().get(0);

        librarian.issueBook(oleg, hamlet,library);
        oleg.showAllBorrowBooks();

        librarian.returnBook(oleg, hamlet,library);
        oleg.showAllBorrowBooks();

        library.showAllActions();

        System.out.println("All added books: " + library.getBooks());
    }
}