import person.*;
import ticket.*;
import java.util.*;

public class Main {
    static List<Person> persons = new ArrayList<>();
    static List<Ticket> tickets = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while(true) {
            System.out.println("\n1. Add Person");
            System.out.println("2. Create Ticket");
            System.out.println("3. View Tickets");
            System.out.println("4. Update Ticket Status");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch(choice) {
                case 1: addPerson(); break;
                case 2: createTicket(); break;
                case 3: viewTickets(); break;
                case 4: updateStatus(); break;
                case 5: System.exit(0);
            }
        }
    }

    static void addPerson() {
        System.out.println("1.Student 2.Staff");
        int type = sc.nextInt();

        System.out.print("ID: "); int id = sc.nextInt();
        System.out.print("Name: "); String name = sc.next();
        System.out.print("Email: "); String email = sc.next();

        if(type == 1) {
            System.out.print("Program: "); String p = sc.next();
            System.out.print("Semester: "); int s = sc.nextInt();
            persons.add(new Student(id,name,email,p,s));
        } else {
            System.out.print("Department: "); String d = sc.next();
            persons.add(new Staff(id,name,email,d));
        }
    }

    static void createTicket() {
        System.out.println("1.Maintenance 2.Cleaning");
        int type = sc.nextInt();

        System.out.print("ID: "); int id = sc.nextInt();
        System.out.print("Title: "); String t = sc.next();
        System.out.print("Desc: "); String d = sc.next();
        System.out.print("Location: "); String l = sc.next();

        if(type == 1)
            tickets.add(new MaintenanceTicket(id,t,d,l));
        else
            tickets.add(new CleaningTicket(id,t,d,l));
    }

    static void viewTickets() {
        for(Ticket t : tickets) {
            System.out.println("ID: "+t.getId()+
                    " Status: "+t.getStatus()+
                    " Priority: "+t.priorityScore());
        }
    }

    static void updateStatus() {
        System.out.print("Enter Ticket ID: ");
        int id = sc.nextInt();

        for(Ticket t : tickets) {
            if(t.getId() == id) {
                System.out.println("1.Assigned 2.Resolved");
                int ch = sc.nextInt();

                if(ch==1) t.setStatus("Assigned");
                else t.setStatus("Resolved");
            }
        }
    }
}
