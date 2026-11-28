public class Magazine extends LibraryItem implements Borrowable{
    private String issue;
    private int lateFee;
    public Magazine(String id,String title,String issue){
        super(id, title);
        this.issue = issue;
        this.lateFee = 1;
    }

@Override
public void borrow() {
    this.isBorrowed = true;
}

    public int getFineRate(){

    }
}
