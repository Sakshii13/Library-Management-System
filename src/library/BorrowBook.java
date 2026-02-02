package library;

import java.util.Scanner;

public class BorrowBook implements IOOperation {
    
    @Override
    public void oper(Database database, User user) {
        
        Scanner s = new Scanner(System.in);
        System.out.println("\nEnter book name:");
        String bookname = s.next();
        
        int i = database.getBook(bookname);
        
        if(i > -1) {
            Book book = database.getBook(i);
            
            
            for(Borrowing b: database.getBrws()) {
                if(b.getBook().getName().equalsIgnoreCase(bookname) && 
                   b.getUser().getName().equalsIgnoreCase(user.getName())) {
                    System.out.println("you have borrowed this book before!");
                    user.menu(database, user);
                    return; 
                }
            }
            
           
            if(book.getBrwcopies() > 0) { 
                Borrowing borrowing = new Borrowing(book, user);
                book.setBrwcopies(book.getBrwcopies() - 1);
                database.borrowBook(borrowing, book, i);
                
                System.out.println("You must return the book before 14 days from now\n"
                        + "Expiry date: " + borrowing.getFinish() + "\nEnjoy");
            } else {
                System.out.println("this book isn't available for borrowing\n");
            }
            
        } else {
            System.out.println("Book doesn't exist!\n");
        }
        
        user.menu(database, user);
    } 
}