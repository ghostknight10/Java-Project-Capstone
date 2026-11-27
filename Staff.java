public class Staff extends Member {
    public Staff(String id,String name){
        super(id, name);
        this.loanPeriod = 21;
        this.maxItems = 4;
    }
}
