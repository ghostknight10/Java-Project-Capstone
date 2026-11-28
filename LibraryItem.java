import java.util.ArrayList;

abstract public class LibraryItem{
    protected String id;
    protected String title;
    public String borrowedBy;
    public int borrowedOn;
    public ArrayList<String> reservationQueue = new ArrayList<>();


    public LibraryItem(String id,String title){
        this.id = id;
        this.title = title;
    }
}