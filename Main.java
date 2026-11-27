import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static ArrayList<LibraryItem> allItems = new ArrayList<>();
    public static void main(String[] args){
        Scanner input  = new Scanner(System.in);
        while(true){
            String[] p = input.nextLine().trim().split("|");
            String[] cmd = p[0].split("_");
            if(cmd[0].equals("ADD")){
                if(cmd[1].equals("BOOK")){
                    allItems.add(new Book(p[1],p[2],p[3]));
                    System.out.println("OK");
                }
                if(cmd[1].equals("MAGAZINE")){
                    allItems.add(new Magazine(p[1],p[2],p[3]));
                    System.out.println("OK");
                }
                if(cmd[1].equals("REFERENCE")){
                    allItems.add(new ReferenceBook(p[1],p[2],p[3]));
                    System.out.println("OK");
                }
            }
            
        }
    }
}
