package library;

import java.util.Scanner;

public class ViewOrders implements IOOperation {
    
    @Override
    public void oper(Database database, User user) {
        
        Scanner s = new Scanner(System.in);
        System.out.println("\nEnter book name:");
        String bookname = s.next();
        
        
        int i = database.getBook(bookname);
        
        if (i > -1) {
            
            System.out.println("\nBook\t\tUser\t\tQty\t\tPrice");
            System.out.println("------------------------------------------------------------");
            
        
            for(Order order : database.getAllOrders()) {
                if (order.getBook().getName().equalsIgnoreCase(bookname)) {
                    System.out.println(order.getBook().getName() + "\t\t" +
                                     order.getUser().getName() + "\t\t" + 
                                     order.getQty() + "\t\t" + 
                                     order.getPrice());
                   
                }
            }
            
          
               System.out.println();
           
        } else {
            
            System.out.println("Book doesn't exist in our system!");
        }
        
        System.out.println();
        user.menu(database, user);
    }
}