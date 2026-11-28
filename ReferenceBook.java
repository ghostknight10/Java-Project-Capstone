public class ReferenceBook extends LibraryItem {
    private String author;
    int lateFee = 0;
    public ReferenceBook(String id,String title,String author){
        super(id, title);
        this.author = author;
    }

    public int lateFee(int extraDays){
        return lateFee*extraDays;
    }
}
