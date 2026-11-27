public class Faculty extends Member {
    public Faculty(String id,String name){
        super(id, name);
        this.loanPeriod = 30;
        this.maxItems = 5;
    }
}
