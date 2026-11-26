import java.util.List;
import java.util.Map;

public class Library {
    private int today;
    private Map<String,LibraryItem> items;
    private Map<String,Member> members;
    private List<Loan> loans;

    public void addItem(LibraryItem item){

    }   

    public void addMember(Member member){

    }

    public int borrow(String memberId,String itemId){

    }
    
    public int returnItem(String itemId){

    }
    public void advance(int days){

    }
    public List<LibraryItem> search(String text){

    }

    public List<Loan> loansOf(String memberId){

    }

    public List<Loan> overdue(){

    }

    public List<LibraryItem> inventory(){

    }



}
