package library;

import java.util.Scanner;

public class Exit implements IOOperation {
    
    Scanner s;
    Database database;
    User user;
    
    @Override
    public void oper(Database database, User user) {
        this.database = database;
        this.user = user;
        s = new Scanner(System.in);
        
        System.out.println("\nAre you sure you want to quit?");
        System.out.println("1. Yes\n2. Main Menu");
        int i = s.nextInt();
        
        if (i == 1) {
            System.out.println("\nWelcome to Library Management System");
            System.out.println("0. Exit\n1. Login\n2. New User");
            
            int num = s.nextInt();
            switch (num) {
                case 1: login(); break;
                case 2: newuser(); break;
                case 0: System.out.println("Goodbye!"); System.exit(0); break;
                default: System.out.println("Invalid Option!"); break;
            }
        } else {
            user.menu(database, user);
        }
    }

    private void login() {
        System.out.println("Enter phone number:");
        String phonenumber = s.next();
        System.out.println("Enter Email:");
        String email = s.next();
        
        int n = database.login(phonenumber, email);
        
        if (n != -1) {
            User loggedInUser = database.getUser(n);
            System.out.println("Welcome back, " + loggedInUser.getName() + "!");
            loggedInUser.menu(database, loggedInUser);
        } else {
            System.out.println("User doesn't exist! Please register first.");
            oper(database, user); 
        }
    }

    private void newuser() {
        System.out.println("Enter Name:");
        String name = s.next();
        System.out.println("Enter Phone Number:");
        String phonenumber = s.next();
        System.out.println("Enter Email:");
        String email = s.next();
        
        System.out.println("1. Admin\n2. Normal User");
        int n2 = s.nextInt();
        User newUser;
        if (n2 == 1) {
            newUser = new Admin(name, email, phonenumber);
        } else {
            newUser = new NormalUser(name, email, phonenumber);
        }
        database.AddUser(newUser);
        System.out.println("User Created Successfully!");
        newUser.menu(database, newUser);
    }
}