public class Student extends Member {
    public Student(String id,String name){
        super(id,name);
        this.loanPeriod = 14;
        this.maxItems = 3;
    }
    @Override
    public void borrowItem(String itemId) {
        System.out.println(String.format("OK due on day %d",loanPeriod));
    }

    public String getId(){
        return this.id;
    }
}
