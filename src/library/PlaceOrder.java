package library;

import java.util.Scanner;

public class PlaceOrder implements IOOperation {
    @Override
    public void oper(Database database, User user) {
        Scanner s = new Scanner(System.in);
        System.out.println("\nEnter book name:");
        String bookname = s.next();

        int i = database.getBook(bookname);
        if (i <= -1) {
            System.out.println("Book doesn't exist!");
        } else {
            Book book = database.getBook(i);
            System.out.println("Enter quantity:");
            int qty = s.nextInt();

            
            Order order = new Order(book, user, book.getPrice(), qty);
            
           
            database.addOrder(order, book, i);
            
            System.out.println("Order placed successfully!\n");
        }
        user.menu(database, user);
    }
}