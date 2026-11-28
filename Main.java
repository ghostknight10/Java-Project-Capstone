import java.util.ArrayList;
import java.util.Comparator;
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
    public static Member searchMember(ArrayList<Member> members, String query){
        for(Member m : members){
            if(m.id.equals(query)){
                return m;
            }
        }
        return null;
    }
    public static void main(String[] args){
        Scanner input  = new Scanner(System.in);
        while(input.hasNextLine()){
            String line = input.nextLine().trim();
            if(line.isEmpty()){
                continue;
            }
            String[] p = line.split("\\|");
            String[] cmd = p[0].split("_");
            try {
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
                    System.out.println("OK");
                }
            }
            if(cmd[0].equals("BORROW")){
                Member m = searchMember(allMembers, p[1]);
                LibraryItem item = searchItem(allItems, p[2]);
                if(m == null){
                    throw new MemberNotFoundException(p[1]);
                } else if(item == null){
                    throw new ItemNotFoundException(p[2]);
                } else if(!(item instanceof Borrowable)){
                    throw new ItemNotAvailableException(p[2] + " cannot be borrowed");
                } else if(searchBorrowedItem(borrowedItems, p[2]) != null){
                    throw new ItemNotAvailableException(p[2] + " is on loan");
                } else if(m.numItems >= m.maxItems){
                    throw new BorrowLimitExceededException(p[1], m.maxItems);
                } else {
                    item.borrowedBy = m.id;
                    item.borrowedOn = daysForward;
                    borrowedItems.add(item);
                    m.numItems++;
                    int dueDay = daysForward + m.loanPeriod;
                    System.out.println("OK due on day " + dueDay);
                }
            }

            if(cmd[0].equals("RETURN")){
                LibraryItem item = searchItem(allItems, p[1]);
                LibraryItem lt = searchBorrowedItem(borrowedItems, p[1]);
                if(item == null){
                    throw new ItemNotFoundException(p[1]);
                } else if(lt == null){
                    throw new ItemNotOnLoanException(p[1]);
                } else {
                    Member m = searchMember(allMembers, lt.borrowedBy);
                    int dueDay = lt.borrowedOn + m.loanPeriod;
                    int daysLate = Math.max(0, daysForward - dueDay);
                    int fine = ((Borrowable) lt).lateFee(daysLate);
                    borrowedItems.remove(lt);
                    lt.borrowedBy = null;
                    m.numItems--;
                    Member nextMember = null;
                    for(int i = 0; i < lt.reservationQueue.size(); i++){
                        Member candidate = searchMember(allMembers, lt.reservationQueue.get(i));
                        if(candidate.numItems < candidate.maxItems){
                            nextMember = candidate;
                            lt.reservationQueue.remove(i);
                            break;
                        }
                    }
                    if(nextMember != null){
                        lt.borrowedBy = nextMember.id;
                        lt.borrowedOn = daysForward;
                        borrowedItems.add(lt);
                        nextMember.numItems++;
                        int newDueDay = daysForward + nextMember.loanPeriod;
                        System.out.println("OK fine " + fine + ", issued to " + nextMember.id + " due on day " + newDueDay);
                    } else {
                        System.out.println("OK fine " + fine);
                    }
                }
            }

            if(cmd[0].equals("ADVANCE")){
                daysForward += Integer.parseInt(p[1]);
                System.out.println("OK today is day " + daysForward);
            }

            if(cmd[0].equals("SEARCH")){
                boolean found = false;
                allItems.sort((a,b) -> a.title.compareTo(b.title));
                for(LibraryItem lt : allItems){
                    if(((lt.title).toLowerCase()).contains(p[1].toLowerCase())){
                        found = true;
                        if(lt instanceof Book){
                            System.out.println(String.format("%s|BOOK|%s",lt.id,lt.title));
                        }
                        if(lt instanceof Magazine){
                            System.out.println(String.format("%s|MAGAZINE|%s",lt.id,lt.title));
                        }
                        if(lt instanceof ReferenceBook){
                            System.out.println(String.format("%s|REFERENCE|%s",lt.id,lt.title));
                        }
                    }
                }
                if(!found){
                    System.out.println("NONE");
                }
            }

            if(cmd[0].equals("LOANS")){
                Member m = searchMember(allMembers, p[1]);
                if(m == null){
                    throw new MemberNotFoundException(p[1]);
                } else {
                    borrowedItems.sort(Comparator.comparingInt((LibraryItem a) -> a.borrowedOn)
                        .thenComparing(a -> a.id));
                    boolean found = false;
                    for(LibraryItem lt: borrowedItems){
                        if(lt.borrowedBy.equals(p[1])){
                            found = true;
                            System.out.println(String.format("%s|%s|%d", lt.id, lt.title, lt.borrowedOn + m.loanPeriod));
                        }
                    }
                    if(!found){
                        System.out.println("NONE");
                    }
                }
            }

            if(cmd[0].equals("OVERDUE")){
                ArrayList<LibraryItem> overdueItems = new ArrayList<>();
                for(LibraryItem lt : borrowedItems){
                    Member m = searchMember(allMembers, lt.borrowedBy);
                    int dueDay = lt.borrowedOn + m.loanPeriod;
                    if(daysForward > dueDay){
                        overdueItems.add(lt);
                    }
                }
                overdueItems.sort(Comparator.comparingInt((LibraryItem a) -> -(daysForward - (a.borrowedOn + searchMember(allMembers, a.borrowedBy).loanPeriod)))
                    .thenComparing(a -> a.id));
                if(overdueItems.isEmpty()){
                    System.out.println("NONE");
                } else {
                    for(LibraryItem lt : overdueItems){
                        Member m = searchMember(allMembers, lt.borrowedBy);
                        int daysLate = daysForward - (lt.borrowedOn + m.loanPeriod);
                        int fine = ((Borrowable) lt).lateFee(daysLate);
                        System.out.println(String.format("%s|%s|%d|%d", lt.id, lt.borrowedBy, daysLate, fine));
                    }
                }
            }

            if(cmd[0].equals("INVENTORY")){
                allItems.sort(Comparator.comparing(a -> a.id));
                if(allItems.isEmpty()){
                    System.out.println("NONE");
                } else {
                    for(LibraryItem lt : allItems){
                        String type = "";
                        if(lt instanceof Book){
                            type = "BOOK";
                        }
                        if(lt instanceof Magazine){
                            type = "MAGAZINE";
                        }
                        if(lt instanceof ReferenceBook){
                            type = "REFERENCE";
                        }
                        String status = "";
                        if(!(lt instanceof Borrowable)){
                            status = "NOT_BORROWABLE";
                        } else if(lt.borrowedBy != null){
                            status = "ON_LOAN|" + lt.borrowedBy;
                        } else {
                            status = "AVAILABLE";
                        }
                        System.out.println(String.format("%s|%s|%s", lt.id, type, status));
                    }
                }
            }
            if(cmd[0].equals("RESERVE")){
                Member m = searchMember(allMembers, p[1]);
                LibraryItem item = searchItem(allItems, p[2]);
                if(m == null){
                    throw new MemberNotFoundException(p[1]);
                } else if(item == null){
                    throw new ItemNotFoundException(p[2]);
                } else if(!(item instanceof Borrowable)){
                    throw new ItemNotAvailableException(p[2] + " cannot be borrowed");
                } else if(searchBorrowedItem(borrowedItems, p[2]) == null){
                    throw new ReservationNotAllowedException(p[2] + " is available");
                } else if(item.borrowedBy.equals(p[1])){
                    throw new ReservationNotAllowedException(p[1] + " already has " + p[2]);
                } else if(item.reservationQueue.contains(p[1])){
                    throw new ReservationNotAllowedException(p[1] + " already reserved " + p[2]);
                } else {
                    item.reservationQueue.add(p[1]);
                    System.out.println("OK reserved");
                }
            }
            } catch(LibraryException e){
                System.out.println("ERROR " + e.getMessage());
            }
        }
        input.close();
    }
}
