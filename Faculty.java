public class Faculty extends Member {
    public Faculty(String id,String name){
        super(id, name);
        this.loanPeriod = 30;
        this.maxItems = 5;
    }

    @Override
    public void borrowItem(String itemId) {
        System.out.println(String.format("OK due on day %d",loanPeriod));
    }

    public String getId(){
        return this.id;
    }
}
