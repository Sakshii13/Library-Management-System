package library;

import java.util.Scanner;

public class Admin extends User {

    public Admin(String name) { 
        super(name);
        this.operations = new IOOperation[] {
            new ViewBooks(),        // Index 0
            new AddBook(),          // Index 1
            new DeleteBook(),       // Index 2
            new Search(),           // Index 3
            new DeleteAllData(),    // Index 4
            new ViewOrders(),       // Index 5 
            new Exit()              // Index 6
        };
    }

    public Admin(String name, String email, String phonenumber) {
        super(name, email, phonenumber);
        this.operations = new IOOperation[] {
            new ViewBooks(),
            new AddBook(),
            new DeleteBook(),
            new Search(),
            new DeleteAllData(),
            new ViewOrders(),
            new Exit()
        };
    }

    @Override
    public void menu(Database database, User user) {
        
        System.out.println("1. View books");
        System.out.println("2. Add Book");
        System.out.println("3. Delete Book");
        System.out.println("4. Search");
        System.out.println("5. Delete All Data");
        System.out.println("6. View orders");
        System.out.println("7. Exit"); 
        
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();

       
        this.operations[n-1].oper(database, user);
    }

    @Override
    public String toString() {
        return name + "<N/>" + email + "<N/>" + phonenumber + "<N/>" + "Admin";
    }
}