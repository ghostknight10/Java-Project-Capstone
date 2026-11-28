abstract public class LibraryItem{
    protected String id;
    protected String title;
    public String borrowedBy;
    public int borrowedOn;


    public LibraryItem(String id,String title){
        this.id = id;
        this.title = title;
    }

    abstract int lateFee(int extraDays);
    // public String getTypeName(){

    // }
}