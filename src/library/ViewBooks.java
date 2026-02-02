package library;

import java.util.ArrayList;

public class ViewBooks implements IOOperation {
	
    @Override 
    public void oper(Database database, User user) {
		
        ArrayList<Book> books = database.getAllBooks();
		
        System.out.println("\n--- View Books ---\n");

       
        String format = "%-15s %-15s %-15s %-15s %-8s %-8s %-8s\n";
		
        
        System.out.printf(format, "Name", "Author", "Publisher", "CLA", "Qty", "Price", "Brw cps");
        System.out.println("-----------------------------------------------------------------------------------------");
		
        for (Book b : books) {
            
            System.out.printf(format, 
                b.getName(), 
                b.getAuthor(), 
                b.getPublisher(), 
                b.getAddress(), 
                b.getQty(), 
                b.getPrice(), 
                b.getBrwcopies());
        }
		
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.println("");
		
        user.menu(database, user);
    }
}