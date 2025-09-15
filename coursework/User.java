package coursework;

import java.util.ArrayList;
import java.util.List;
public class User {

    private String name;
    private List<Book> borrowedBooks = new ArrayList<>();

    public User(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void addBorrowBook(Book b){
        borrowedBooks.add(b);
    }

    public void returnBook(Book b){
        borrowedBooks.remove(b);
    }

    public void showAllBorrowBooks(){
        System.out.println("All borrowed books: ");
        for (Book b: borrowedBooks){
            System.out.println(b);
        }
    }

    @Override
    public String toString(){
        return "User " + name;
    }

}
