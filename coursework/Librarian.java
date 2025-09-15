package coursework;

public class Librarian extends User{

    public Librarian(String name){
        super(name);
    }

    public void issueBook(User user, Book book, Library library){
        if (book.isStatus()){
            user.addBorrowBook(book);
            book.borrow();
            String action = user.getName() + " Borrowed \"" + book.getTitle();
            library.addAction(action);
        }
        else {
            System.out.println("No book");
            library.addAction("no Book");
        }

    }

    public void returnBook(User user, Book book, Library library){
        if (!book.isStatus()){
            user.returnBook(book);
            book.giveBack();
            String action = user.getName() + " returned \"" + book.getTitle();
            library.addAction(action);
        }
        else {
            System.out.println("not borrowed");
            library.addAction("not borrowed");
        }


    }

    public void registerBook(Book book, Library library){
        library.addBook(book);
    }
    public void registerBook(String title, String author, int year, Library library){
        Book book = new Book(title,author,year);
        library.addBook(book);

    }



}
