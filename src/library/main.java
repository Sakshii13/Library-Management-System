package library;

import java.util.Scanner;

public class main {
    
    static Scanner s;
    static Database database;

    public static void main(String[] args) {
        
        database = new Database();
        s = new Scanner(System.in); 
        int num;
        
       
       
            System.out.println("\nWelcome to Library Management System");
            System.out.println("0. Exit\n1. Admin Login\n2. New User");
            
            num = s.nextInt();
            
            switch (num) {
                case 1: login(); break;
                case 2: newuser(); break;
                
            }
     
    }

    private static void login() {
        System.out.println("Enter phone number:");
        String phonenumber = s.next();
        System.out.println("Enter Email:");
        String email = s.next();
        
        int n = database.login(phonenumber, email);
                
        if (n != -1) {
            User user = database.getUser(n);
            System.out.println("Welcome back, " + user.getName() + "!");
            user.menu(database, user);
        } else {
            System.out.println("User doesn't exist! Please register first.");
        }
    }
    
    private static void newuser() {
       
        s.nextLine(); 
        
        System.out.println("Enter name:");
        String name = s.nextLine(); 
        
        if(database.userExists(name)) {
        	System.out.println("user exist");
        	newuser();
        }
        System.out.println("Enter phone number:");
        String phonenumber = s.next();
        
        System.out.println("Enter email:");
        String email = s.next();
        
        System.out.println("Register as:\n1. Admin\n2. Normal User");
        int n2 = s.nextInt();
        
        User user;
        if (n2 == 1) {
            user = new Admin(name, email, phonenumber);
        } else {
            user = new NormalUser(name, email, phonenumber);
        }
        
        database.AddUser(user);
        System.out.println("User Created Successfully!");
        
       
        user.menu(database, user);
    }
}