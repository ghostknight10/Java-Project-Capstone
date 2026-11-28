abstract public class Member {
    protected String id;
    protected String name;
    protected int numItems;
    protected int maxItems;
    protected int loanPeriod;


    public Member(String id,String name){
        this.id = id;
        this.name = name; 
    }
    public void borrowItem(String itemId){}
}
