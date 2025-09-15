package coursework;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books = new ArrayList<>();
    private List<String> actionsLog = new ArrayList<>();
    private static int totalAddedBooks = 0;

    private static void registerNewBook(){
        totalAddedBooks++;
    }
    public void addBook(Book book){
        if (book == null) return;
        books.add(book);
        registerNewBook();
        actionsLog.add("Book added: " + book.getTitle());
        System.out.println(book.getTitle() + " add to the library");
    }

    public List<Book> getBooks(){
        return books;
    }

    public void addAction(String action){
        actionsLog.add(action);
    }
    public static int getTotalBooks(){
        return totalAddedBooks;
    }
    
    public void showBooks(){
        System.out.println("All books: ");
        for (Book b: books){
            System.out.println(b);
        }
    }

    public void showAllActions(){
        System.out.println("All actions: ");
        if (actionsLog.isEmpty())
            System.out.println("No actions");
        else
            for (String act: actionsLog){
                System.out.println(act);
            }
    }




}
