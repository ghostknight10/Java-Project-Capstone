public class Book extends LibraryItem implements Borrowable{
    private String author;
    private int lateFee;
    public Book(String id,String title,String author){
        super(id,title);
        this.author = author;
        this.lateFee = 2;
    }

    public int lateFee(int extraDays){
        return lateFee*extraDays;
    }
}
