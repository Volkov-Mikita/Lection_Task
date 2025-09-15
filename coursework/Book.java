package coursework;

public class Book {

    private String title;
    private String author;
    private int year;
    private boolean status;

    public Book(String title, String author, int year){
        this.title = title;
        this.author = author;
        this.year = year;
        this.status = true;
    }

    public String getTitle(){
        return title;
    }

    public String getAuthor(){
        return author;
    }

    public int getYear(){
        return year;
    }
    public boolean isStatus(){
        return status;
    }

    public void borrow(){
        status = false;
    }

    public void giveBack(){
        status = true;
    }


    @Override
    public String toString(){
        return "\"" + title + "\" by " + author + "(" + year + ") -" + (status ? "Available" : "Borrowed");
    }

}
