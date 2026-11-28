public class Staff extends Member {
    public Staff(String id,String name){
        super(id, name);
        this.loanPeriod = 21;
        this.maxItems = 4;
    }

    @Override
    public void borrowItem(String itemId) {
        System.out.println(String.format("OK due on day %d",loanPeriod));
    }

    public String getId(){
        return this.id;
    }
}
