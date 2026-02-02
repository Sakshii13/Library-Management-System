package library;

import java.util.Scanner;

public class ReturnBooks implements IOOperation {
    @Override 
    public void oper(Database database, User user) {
        
        System.out.println("Enter book name: ");
        Scanner s = new Scanner(System.in);
        String bookname = s.next();
        
        boolean found = false;

        if (!database.getBrws().isEmpty()) {
            for (Borrowing b : database.getBrws()) {
                if (b.getBook().getName().equalsIgnoreCase(bookname) &&
                    b.getUser().getName().equalsIgnoreCase(user.getName())) {
                    
                    found = true;
                    Book book = b.getBook();
                    int i = database.getBook(book.getName()); 
                    
                   
                    if (b.getDaysLeft() < 0) {
                        System.out.println("You are late! \n"
                                + "You have to pay " + Math.abs(b.getDaysLeft() * 50) + " as fine\n");
                    }
                    
                    book.setBrwcopies(book.getBrwcopies() + 1); 
                    database.returnBook(b, book, i); 
                    System.out.println("Book returned successfully!\nThank you!\n");
                    break; 
                }
            }
        }

        if (!found) {
            System.out.println("You didn't borrow this book!\n");
        }
        
        user.menu(database, user);
    }
}