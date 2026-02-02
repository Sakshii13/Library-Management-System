package library;

import java.util.Scanner;

public class CalculateFine implements IOOperation {
    @Override 
    public void oper(Database database, User user) {
        
        System.out.println("Enter book name: ");
        Scanner s = new Scanner(System.in);
        String bookname = s.next();
        
        boolean found = false;
        
        for(Borrowing b : database.getBrws()) {
           
            if(b.getBook().getName().equalsIgnoreCase(bookname) && 
               b.getUser().getName().equalsIgnoreCase(user.getName())) {
                
                found = true;
                int daysLeft = b.getDaysLeft();
                
                if(daysLeft < 0) {
                   
                    int fineAmount = Math.abs(daysLeft) * 50; 
                    System.out.println("You are late!");
                    System.out.println("You have to pay " + fineAmount + " as fine\n");
                } else {
                    System.out.println("Days left: " + daysLeft);
                    System.out.println("You don't have to pay fine yet.\n");
                }
                break; 
            }
        }
        
        if(!found) {
            System.out.println("Borrowing record not found for this book!\n");
        }
        
        user.menu(database, user);
    }
}