public class Student extends Member {
    public Student(String id,String name){
        super(id,name);
        this.loanPeriod = 14;
        this.maxItems = 3;
    }
}
