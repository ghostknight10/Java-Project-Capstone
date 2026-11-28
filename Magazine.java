public class Magazine extends LibraryItem implements Borrowable{
    private String issue;
    private int lateFee;
    public Magazine(String id,String title,String issue){
        super(id, title);
        this.issue = issue;
        this.lateFee = 1;
    }

    public int lateFee(int extraDays){
        return lateFee*extraDays;
    }
}
