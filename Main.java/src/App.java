import static java.lang.System.out;
import java.util.Scanner;
import java.util.ArrayList;

class Book{
    String bookTitle, authorName, genre;
    int key, copiesAvailable;

    Book(String bookTitle, String authorName, String genre, int key, int copiesAvailable){
        this.bookTitle = bookTitle;
        this.authorName = authorName;
        this.genre = genre;
        this.key = key;
        this.copiesAvailable = copiesAvailable;
    }

    @Override
    public String toString(){
        return "(" + this.bookTitle + ") by: " + this.authorName + " | Genre: " + this.genre + " | key: " + this.key + " | #Copies: " + this.copiesAvailable;
    }

    void addNewBook(Scanner scanner){
        out.println("==============================================-----------------====================================================");
        out.println("=============================================|Add a New Book|======================================================");
        out.println("==============================================-----------------====================================================");
        out.print("Enter Book Title: ");
        bookTitle = scanner.nextLine();
        out.print("Enter Author's Full Name: ");
        authorName = scanner.nextLine();
        out.print("Enter Genre: ");
        genre = scanner.nextLine();
        out.print("Enter Key Number(3 digits): ");
        key = scanner.nextInt();
        out.print("Enter The Number Of Copies Available: ");
        copiesAvailable = scanner.nextInt();
        out.println("=================================================================================================================");
        out.println("\n{"+ bookTitle + "} Has Been Added Successfully !");
        out.println("=================================================================================================================");

    }
    int searchBooksByKey(ArrayList<Book> books, int key){
        for (int i = 0; i < books.size(); i++){
            if (books.get(i).key == key) return i;
        }
        return -1;
    }

    void booksAvailable(ArrayList<Book> books){
        books.add(new Book("The Midnight Library", "Matt Haig", "Fantasy", 183, 5));
        books.add(new Book("Where the Crawdads Sing", "Delia Owens", "Mystery", 247, 7));
        books.add(new Book("Project Hail Mary", "Andy Weir", "Science Fiction", 359, 4));
        books.add(new Book("Circle", "Madeline Miller", "Mythology", 402, 6));
        books.add(new Book("The Henna Artist", "Alka Joshi", "Historical Fiction", 518, 3));
        books.add(new Book("Pachinko", "Min Jin Lee", "Historical Fiction", 621, 5));
        books.add(new Book("Educated", "Tara Westover", "Memoir", 734, 8));
        books.add(new Book("The Vanishing Half", "Brit Bennett", "Literary Fiction", 805, 4));
        books.add(new Book("The Giver", "Lois Lowry", "Dystopian", 896, 7));
        books.add(new Book("Dune", "Frank Herbert", "Science Fiction", 978, 6));
    }

    void removeBook(ArrayList<Book> books, Scanner scanner){
        //booksAvailable(books);
        out.println("=============================================---------------=======================================================");
        out.println("============================================|Remove a Book|========================================================");
        out.println("=============================================---------------=======================================================");
        out.println("Books Available in The Library: ");
        out.println("===================================================================================================================");
        for(int i=0; i<books.size(); i++){
            out.println((i+1) + "- " + books.get(i) + "\n");
        }
        out.println("===================================================================================================================");
        out.print("Enter the Name of The Book You Would Like to Remove: ");
        String removingName = scanner.nextLine();

        boolean removed = false;
        for(int i=0; i<books.size(); i++){
            if(books.get(i).bookTitle.equalsIgnoreCase(removingName)){
                books.remove(i);
                removed = true;
                break;
            }
        }
        
        if(removed){
            for(int i=0; i<books.size(); i++){
                out.println((i+1) + "- " + books.get(i) + "\n");
            }
            out.println("===================================================================================================================");
            out.println("\n" + "The Book {" + removingName + "} Has Been Removed Successfully !" + "\n");
        }
        else{
            out.println("\n" + "The book (" + removingName + ") is unavailable in the library" + "\n");
            out.println("===================================================================================================================");
        }
    }

    void displayBooks(ArrayList<Book> books){
        out.println("============================================-----------------====================================================");
        out.println("===========================================|Display All Books|===================================================");
        out.println("============================================-----------------====================================================");
        for(int i=0; i<books.size(); i++){
            out.println((i+1) + "- " + books.get(i) + "\n");
        }
    }
}



class Member{
    String name, email;
    char gender, status;;
    int phoneNumber, age, birthdate, id;

    Member(String name, String email, char status, char gender, int phoneNumber, int age, int birthdate, int id){
        this.name= name;
        this.email = email;
        this.status = status;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.age = age;
        this.birthdate = birthdate;
        this.id = id;
    }

    void addMember(ArrayList<Member> members, Scanner scanner){
        out.println("============================================--------------------====================================================");
        out.println("===========================================|Register New Member|====================================================");
        out.println("============================================--------------------====================================================");

        out.print("Enter Full Name (First & Last): ");
        name = scanner.nextLine();
        out.print("Enter Year Of Birth: ");
        birthdate = scanner.nextInt();
        scanner.nextLine();
        out.print("Enter Your Phone Number: ");
        phoneNumber = scanner.nextInt();
        scanner.nextLine();
        out.print("Enter Your Email: ");
        email = scanner.nextLine();
        out.print("Enter Your Gender(M/F): ");
        gender = scanner.next().charAt(0);
        scanner.nextLine();
        out.print("Select Work Status( (U) -> Unemployed / (E) -> Employed): ");
        status = scanner.next().charAt(0);
        scanner.nextLine();
        out.print("Enter Your ID #: ");
        id = scanner.nextInt();
        age = 2025 - birthdate; 
        scanner.nextLine();
        Member member = new Member(name, email, status, gender, phoneNumber, age, birthdate, id);
        members.add(member);
        out.println("===================================================================================================================");
        out.printf("Member {%s} Has Been Added Successfully !", name);
        out.println();
        out.println("===================================================================================================================");
    }

    @Override
    public String toString(){
        return "Name: "+ this.name + " | Email: " + this.email + " | Work Status: " + this.status + " | gender: " + this.gender + " | Phone Number: " + this.phoneNumber + " | age: " + this.age + " | birthdate: " + this.birthdate + " | id: " + this.id + " |";
    }

    void displayMembers(ArrayList<Member> members){
        out.println("============================================---------------------====================================================");
        out.println("===========================================|View All Members|=========================================================");
        out.println("============================================---------------------====================================================");
        out.println();
        if(members.isEmpty()) out.println("There Are No Members At The Moment !");
        else{
            for(int i=0; i<members.size(); i++){
                out.println("Member (#"+ (i+1) + ") "+ members.get(i) + "\n");
            }
        }
    }

    void availableMembers(ArrayList<Member> members){
        members.add(new Member("Alice Johnson", "alice.johnson@gmail.com", 'E', 'F', 1234567890, 28, 1997, 101));
        members.add(new Member("Bob Smith", "bob.smith@gmail.com", 'U', 'M', 23456901, 35, 1990, 102));
        members.add(new Member("Catherine Lee", "catherine.lee@gmail.com", 'E', 'F', 34789012, 22, 2003, 103));
        members.add(new Member("Daniel Brown", "daniel.brown@gmail.com", 'E', 'M', 45890123, 30, 1995, 104));
        members.add(new Member("Ella Davis", "ella.davis@gmail.com", 'U', 'F', 56901234, 26, 1999, 105));
        members.add(new Member("Frank Wilson", "frank.wilson@gmail.com", 'E', 'M', 67890125, 40, 1985, 106));
        members.add(new Member("Grace Miller", "grace.miller@gmail.com", 'E', 'F', 78901236, 33, 1992, 107));
        members.add(new Member("Henry Garcia", "henry.garcia@gmail.com", 'U', 'M', 89012345, 19, 2006, 108));
        members.add(new Member("Isabella Martinez", "isabella.martinez@gmail.com", 'E', 'F', 90195431, 45, 1980, 109));
        members.add(new Member("Jack Thomas", "jack.thomas@gmail.com", 'U', 'M', 1122334455, 24, 2001, 110));
    }
 
    
    void removeMember(ArrayList<Member> members, Scanner scanner){
        out.println("============================================---------------------====================================================");
        out.println("===========================================|Remove a Member|=========================================================");
        out.println("============================================---------------------====================================================");
        out.print("Enter The ID Of The Member You Would Like To Remove: ");
        int removeID = scanner.nextInt();
        boolean removed = false;
        String removedName = "";
        for(int i = 0; i < members.size(); i++){
            if(members.get(i).id == removeID){
                removedName = members.get(i).name;
                members.remove(i);
                removed = true;
                break;
            }
        }
        if(removed) out.println("Member {" + removedName + "} Has Been Removed Successfully!");
        else out.println("Member with ID {" + removeID + "} not found.");
        out.println("===================================================================================================================");
        displayMembers(members);
    }

    int searchMembersByID(ArrayList<Member> members, Scanner scanner){
        out.println("============================================----------------=========================================================");
        out.println("===========================================|Search a Member|=========================================================");
        out.println("============================================----------------=========================================================");
        out.print("Enter The ID Of The Member You Are Searching For: ");
        int searchID = scanner.nextInt();
        scanner.nextLine();
        boolean found = false;
        for(int i=0; i<members.size(); i++){
            if(members.get(i).id == searchID){
                out.println("Member Found !" + "\n" + members.get(i));
                found = true;
                break;
            }

        }
        if(!found) out.println("Member With ID {" + searchID+ "} Doesn't Exist !");
        out.println("===================================================================================================================");
        return -1;
    }
}

class Reservation{
    String status, memberName, dueDate, reservationDate, bookTitle; //(pending, active, cancelled
    boolean returned, reserved = false;
    int id;

    Reservation(String status, String dueDate, String reservationDate, int id, String bookTitle){
        this.status = status;
        this.dueDate = dueDate;
        this.reservationDate = reservationDate;
        this.id = id;
        this.bookTitle = bookTitle;
    }

    void displayReservationMenu(){
        out.println("=====================================================------------------================================================");
        out.println("=====================================================|Book Reservation|================================================");
        out.println("=====================================================------------------================================================");
        out.print("1-Add Reservation\n2-Cancel Reservation\n3-View All Reservations\n4-Search Reservation\n5-Return To Main Menu" + "\n");
        out.println("=======================================================================================================================");
        out.print("Enter Your Choice: ");
    }

    @Override
    public String toString(){
        return "Name : " + this.memberName + " | ID: (#" + this.id + ") | Reservation Date: " + this.reservationDate + " | Due Date: " + this.dueDate + " | Status: " + this.status;
    }

    void addReservation(ArrayList<Reservation> reservations, ArrayList<Book> books, Scanner scanner){
        out.println("======================================================-----------------===================================================");
        out.println("======================================================|Add Reservation|===================================================");
        out.println("======================================================-----------------===================================================");
        int newID = -1;
        out.print("Enter Your Full Name(First & Last): ");
        memberName = scanner.nextLine();
        out.print("Enter The Name Of The Book You Would Like To Reserve: ");
        String reserveName = scanner.nextLine();
        for(int i=0; i<books.size(); i++){
            Book book = books.get(i);
            if(books.get(i).bookTitle.equalsIgnoreCase(reserveName)){
                if(books.get(i).copiesAvailable > 0){
                    book.copiesAvailable--;
                    out.print("Enter Reservation Date (DD/MM/YYYY): ");
                    reservationDate = scanner.nextLine();
                    out.print("Enter Reservation's Due Date (DD/MM/YYYY): ");
                    dueDate = scanner.nextLine();
                    reserved = true;
                    newID = reservations.size() + 1;
                    status = "Active";
                    Reservation memberReservation = new Reservation(status, dueDate, reservationDate, newID, reserveName);
                    memberReservation.memberName = memberName;
                    reservations.add(memberReservation);
                } 

                else{
                    out.println("===================================================================================================================");
                    out.println("Sorry, No Copies Of This Book Are Currently Available !");
                    out.println("===================================================================================================================");
                    reserved = false;
                }
                break;
            }
        }

        if(reserved){
            out.println("===================================================================================================================");
            out.println("Reservation Of Book {" + reserveName + "} Has Been Added Successfully !");
            out.println("Reservation ID: {" + newID + "}");
            out.println("===================================================================================================================");
        }
    }

    void viewAllReservations(ArrayList<Reservation> reservations){
        out.println("============================================----------------------=====================================================");
        out.println("============================================|View All Reservations|====================================================");
        out.println("============================================----------------------=====================================================");
        
        if(reservations.isEmpty()){
            out.println("===================================================================================================================");
            out.println("There Are No Reservations At The Moment !");
            out.println("===================================================================================================================");
        }
        else{

            for(int i=0; i<reservations.size(); i++){
                out.println("Reservation (#" +(i+1) + ") " + reservations.get(i));
                out.println("=======================================================================================================================");
            }
            
        }
    }

    void searchReservations(ArrayList<Reservation> reservations, Scanner scanner){
        out.println("============================================---------------------======================================================");
        out.println("============================================|Search Reservations|======================================================");
        out.println("============================================---------------------======================================================");
        out.print("Enter Reservation ID: ");
        int reservationID = scanner.nextInt();
        scanner.nextLine();
        boolean reservationFound = false;
        for(int i=0; i<reservations.size(); i++){
            if(reservationID == reservations.get(i).id){
                out.println("===================================================================================================================");
                out.println("Reservation Found !" + "\n" + reservations.get(i));
                out.println("===================================================================================================================");
                reservationFound = true;
                break;
            }
        }
        if(!reservationFound){
            out.println("===================================================================================================================");
            out.println("Member With ID {" + reservationID+ "} Doesn't Exist !");
            out.println("===================================================================================================================");
        }
    }

    void cancelReservation(ArrayList<Reservation> reservations, ArrayList<Book> books, Scanner scanner){
        out.println("============================================---------------------======================================================");
        out.println("===========================================|Cancel a Reservation|======================================================");
        out.println("============================================---------------------======================================================");

        out.print("Enter Reservation ID to cancel: ");
        int reservationID = scanner.nextInt();
        scanner.nextLine();
        boolean found = false;

        for (int i = 0; i < reservations.size(); i++) {
            if (reservations.get(i).id == reservationID) {
                found = true;

            if (reservations.get(i).status.equalsIgnoreCase("Cancelled")) {
                out.println("Reservation ID {" + reservationID + "} is already cancelled.");
                break;
            }

                reservations.get(i).status = "Cancelled";
                reservations.get(i).returned = true;
            for (int j = 0; j < books.size(); j++) {
                if (books.get(j).bookTitle.equalsIgnoreCase(reservations.get(i).bookTitle)) {
                    books.get(j).copiesAvailable++;
                    break;
                }
            }

            out.println("Reservation ID {" + reservationID + "} has been successfully cancelled.");
            break;
        }
    }

    if (!found) out.println("No reservation found with ID {" + reservationID + "}.");

    out.println("======================================================================================================================");
    }


}

public class App{
    public static void displayMenu(){
        out.println("=========================================-------------------------=================================================");
        out.println("========================================|Library Management System|================================================");
        out.println("=========================================-------------------------=================================================");
        out.println("===================================================================================================================");
        out.println("===============================================|Main Menu|=========================================================");
        out.println("1-Add a New Book\n2-Remove a Book\n3-Search a Book\n4-View All Books\n5-Reserve a Book\n6-Register a New Member\n7-Remove a Member\n8-View All Members\n9-Search a Member\n10-Exit");
        out.println("===================================================================================================================");
}
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();
        ArrayList<Member> members = new ArrayList<>();
        ArrayList<Reservation> reservations = new ArrayList<>();
        Book book = new Book("", "", "", 0, 0);
        Member member = new Member("", "", 'U', 'M', 0, 0, 0, 0);
        Reservation reservation = new Reservation("Pending", "", "", 0, "");

        book.booksAvailable(books);
        member.availableMembers(members);
        int choice = -1;

        do{
            displayMenu();
            out.print("Enter Your Choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            switch(choice){
                case 1 -> {
                    book.addNewBook(scanner);
                    books.add(book);
                }

                case 2 ->{
                    book.removeBook(books, scanner);
                }

                case 3 ->{
                    out.println("============================================-----------------====================================================");
                    out.println("===========================================|Search a Book|===================================================");
                    out.println("============================================-----------------====================================================");
                    out.print("Enter The Key Of The Book You Are Searching For: ");
                    int key = scanner.nextInt();
                    book.searchBooksByKey(books,key);
                    int index = book.searchBooksByKey(books,key);
                    if(index != -1) out.println("Book Found: " + "\n" +  "{" + books.get(index) + "}");
                    else out.println("The Book Key {" + key + "} You Are Searching For is Unavailable !");
                    out.println("=================================================================================================================");
                }

                case 4 ->{
                    book.displayBooks(books);
                }

                case 5 ->{
                    int reservationChoice = -1;
                    do{
                        reservation.displayReservationMenu();
                        reservationChoice = scanner.nextInt();
                        scanner.nextLine();
                        switch(reservationChoice){
                            case 1 -> reservation.addReservation(reservations, books, scanner);
                            case 2 -> reservation.cancelReservation(reservations, books, scanner);
                            case 3 -> reservation.viewAllReservations(reservations);
                            case 4 -> reservation.searchReservations(reservations, scanner);
                            case 5 -> {
                                out.println("Returning To Main Menu. . .");
                                continue;
                            }
                            default -> out.println("Invalid Option. Please Try Again !");
                        }
                    }while(reservationChoice != 5);

                }

                case 6 ->{
                    member.addMember(members, scanner);
                }

                case 7->{
                    member.removeMember(members, scanner);
                }

                case 8 ->{
                    member.displayMembers(members);
                }

                case 9->{
                    member.searchMembersByID(members, scanner);
                }

                case 10 ->{
                    out.println("\nThank You For Using Our Library Management System !" + "\n");
                }

                default -> out.println("\n" + "Invalid Option! Please Try Again" + "\n");
                
            }

        }while(choice !=10);

    }
}
