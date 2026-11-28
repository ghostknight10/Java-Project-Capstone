import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static ArrayList<LibraryItem> allItems = new ArrayList<>();
    static ArrayList<Member> allMembers = new ArrayList<>();
    static ArrayList<LibraryItem> borrowedItems = new ArrayList<>();
    public static LibraryItem searchBorrowedItem(ArrayList<LibraryItem> items,String query){
        for(LibraryItem i : items){
            if(i.id.equals(query)){
                return i;
            }
        }
        return null;
    }
    static int daysForward = 0;
    public static LibraryItem searchItem(ArrayList<LibraryItem> items,String query){
        for(LibraryItem i : items){
            if(i.id.equals(query)){
                return i;
            }
        }
        return null;
    }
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
                if(cmd[1].equals("MEMBER")){
                    if(p[3].equals("STUDENT")){
                        allMembers.add(new Student(p[1],p[2]));
                    }
                    if(p[3].equals("STAFF")){
                        allMembers.add(new Staff(p[1],p[2]));
                    }
                    if(p[3].equals("FACULTY")){
                        allMembers.add(new Faculty(p[1],p[2]));
                    }
                }
            }
            if(cmd[0].equals("BORROW")){
                for(Member m: allMembers){
                    if(m.equals(cmd[1])){
                        if(m.numItems < m.maxItems){
                            if(searchItem(allItems,cmd[2]) != null){
                                LibraryItem i = searchBorrowedItem(allItems, cmd[2]);
                                if(m instanceof Student){
                                    i.borrowedBy = "St";
                                }
                                if(m instanceof Faculty){
                                    i.borrowedBy = "f";
                                }
                                if(m instanceof Staff){
                                    i.borrowedBy = "Sf";
                                }
                                borrowedItems.add(i);
                                m.numItems++;
                            }
                        }
                    }
                }
            }

            if(cmd[0].equals("RETURN")){
                LibraryItem lt = searchBorrowedItem(borrowedItems,cmd[1]);
                if( lt != null){
                    if(lt.borrowedBy.equals("f")){
                        if(daysForward >= 30){
                            System.out.println(String.format("OK fine %d", lt.lateFee(daysForward-30)));
                        }
                        else{
                            System.out.println(String.format("OK fine 0"));
                        }
                    }


                    if(lt.borrowedBy.equals("St")){
                        if(daysForward >= 14){
                            System.out.println(String.format("OK fine %d", lt.lateFee(daysForward-14)));
                        }
                        else{
                            System.out.println(String.format("OK fine 0"));
                        }
                    }

                    if(lt.borrowedBy.equals("Sf")){
                        if(daysForward >= 21){
                            System.out.println(String.format("OK fine %d", lt.lateFee(daysForward-21)));
                        }
                        else{
                            System.out.println(String.format("OK fine 0"));
                        }
                    }
                }
            }



            
        }
    }
}
