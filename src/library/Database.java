package library;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Database {
    private ArrayList<User> users = new ArrayList<User>();
    private ArrayList<Book> books = new ArrayList<Book>();
    private ArrayList<String> booksnames = new ArrayList<String>(); 
    private ArrayList<Order> orders = new ArrayList<Order>(); 
    private ArrayList<Borrowing> borrowings = new ArrayList<Borrowing>();
    
    private String folderPath = "D:\\LibraryManagementSystem";
    private File usersfile = new File(folderPath + "\\Users.txt"); 
    private File bookfile = new File(folderPath + "\\Books.txt");
    private File ordersfile = new File(folderPath + "\\Orders.txt");
    private File borrowingfile = new File(folderPath + "\\borrowings.txt");
    private File folder = new File(folderPath);
    
    public Database() {
        if (!folder.exists()) folder.mkdirs();
        try {
            if (!usersfile.exists()) usersfile.createNewFile();
            if (!bookfile.exists()) bookfile.createNewFile();
            if (!ordersfile.exists()) ordersfile.createNewFile();
            if (!borrowingfile.exists()) borrowingfile.createNewFile();
        } catch (Exception e) {
            System.err.println("File Error: " + e.getMessage());
        }
       
        getUsers(); 
        getBooks(); 
        getOrders();
        getBorrowings();
    }
    
    public int getBook(String name) {
        int index = -1;
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getName().equalsIgnoreCase(name)) {
                index = i;
                break;
            }
        }
        return index;
    }

    public Book getBook(int i) {
        return books.get(i);
    }

    public void AddUser(User s) {
        users.add(s);
        saveUsers(); 
    }
    
    public int login(String phonenumber, String email) {
        int n = -1;
        for (User s : users) {
            if (s.getPhoneNumber().equals(phonenumber) && s.getEmail().equals(email)) {
                n = users.indexOf(s);
                break;
            }
        }
        return n;
    }

    public User getUser(int n) { return users.get(n); }

    public ArrayList<Book> getAllBooks() {
        return books;
    }

    private void getUsers() {
        users.clear();
        try {
            BufferedReader br = new BufferedReader(new FileReader(usersfile));
            String line;
            while ((line = br.readLine()) != null) {
                String[] a = line.split("<N/>");
                if (a.length >= 4) {
                    User user = a[3].trim().equals("Admin") ? 
                                new Admin(a[0], a[1], a[2]) : 
                                new NormalUser(a[0], a[1], a[2]);
                    users.add(user);
                }
            }
            br.close();
        } catch (Exception e) {}
    }

    private void saveUsers() {
        try {
            PrintWriter pw = new PrintWriter(usersfile);
            for (User u : users) pw.print(u.toString() + "<NewUser/>\n");
            pw.close();
        } catch (Exception e) {}
    }

    public void AddBook(Book book) {
        books.add(book);
        booksnames.add(book.getName());
        saveBooks();
    }

    private void getBooks() {
        books.clear();
        booksnames.clear();
        try {
            BufferedReader br = new BufferedReader(new FileReader(bookfile));
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.isEmpty()) {
                    String[] bData = line.split("<NewBook/>");
                    for (String s : bData) {
                        Book b = parseBook(s);
                        if (b != null) {
                            books.add(b);
                            booksnames.add(b.getName());
                        }
                    }
                }
            }
            br.close();
        } catch (Exception e) {}
    }

    public void saveBooks() {
        try {
            PrintWriter pw = new PrintWriter(bookfile);
            for (Book b : books) pw.print(b.toString2() + "<NewBook/>\n");
            pw.close();
        } catch (Exception e) {}
    }

    public Book parseBook(String s) {
        String[] a = s.split("<N/>");
        if (a.length < 7) return null;
        Book book = new Book();
        book.setName(a[0]);
        book.setAuthor(a[1]);
        book.setPublisher(a[2]);
        book.setAddress(a[3]);
        book.setQty(Integer.parseInt(a[4].trim()));
        book.setPrice(Double.parseDouble(a[5].trim()));
        book.setBrwcopies(Integer.parseInt(a[6].trim()));
        return book;
    }

    public void deleteBook(int i) {
        books.remove(i);       
        booksnames.remove(i);  
        saveBooks();           
    }
    
    public void deleteAllData() {
        try {
            if (usersfile.exists()) usersfile.delete();
            if (bookfile.exists()) bookfile.delete();
            if (ordersfile.exists()) ordersfile.delete();
            if (borrowingfile.exists()) borrowingfile.delete();
            
            usersfile.createNewFile();
            bookfile.createNewFile();
            ordersfile.createNewFile();
            borrowingfile.createNewFile();
            
            users.clear();
            books.clear();
            orders.clear();
            borrowings.clear();
            booksnames.clear();
            System.out.println("All data deleted successfully!");
        } catch (Exception e) {}
    }

    public void addOrder(Order order, Book book, int bookindex) {
        orders.add(order);
        books.set(bookindex, book);
        saveOrders();
        saveBooks();
    }

    private void saveOrders() {
        try {
            PrintWriter pw = new PrintWriter(ordersfile);
            for (Order order : orders) {
                pw.println(order.toString2() + "<NewOrder/>"); 
            }
            pw.close();
        } catch (Exception e) {}
    }

    private void getOrders() {
        orders.clear();
        try {
            BufferedReader br = new BufferedReader(new FileReader(ordersfile));
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.isEmpty()) {
                    String[] oData = line.split("<NewOrder/>");
                    for (String s : oData) {
                        Order order = parseOrder(s);
                        if (order != null) orders.add(order);
                    }
                }
            }
            br.close();
        } catch (Exception e) {}
    }
    
   
    public boolean userExists(String name) {
        for (User user : users) {
            if (user.getName().equalsIgnoreCase(name)) return true;
        }
        return false;
    }

    private User getUserByName(String name) {
        for (User user : users) {
            if (user.getName().equalsIgnoreCase(name)) return user;
        }
        return null;
    }

    private Order parseOrder(String s) {
        String[] a = s.split("<N/>");
        if (a.length < 4) return null;
        int bookIndex = getBook(a[0]);
        if (bookIndex == -1) return null;
        User u = getUserByName(a[1]);
        if (u == null) return null;
        return new Order(books.get(bookIndex), u, Double.parseDouble(a[2]), Integer.parseInt(a[3].trim()));
    }

    public ArrayList<Order> getAllOrders() {
        return orders;
    }

    private void saveBorrowings() {
        try {
            PrintWriter pw = new PrintWriter(borrowingfile);
            for (Borrowing borrowing : borrowings) {
                pw.println(borrowing.toString2() + "<NewBorrowing/>"); 
            }
            pw.close();
        } catch (Exception e) {
            System.out.println(e.toString());
        }
    }

    private void getBorrowings() {
        borrowings.clear();
        try {
            BufferedReader br = new BufferedReader(new FileReader(borrowingfile));
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.isEmpty()) {
                    String[] bData = line.split("<NewBorrowing/>");
                    for (String s : bData) {
                        Borrowing borrowing = parseBorrowing(s);
                        if (borrowing != null) borrowings.add(borrowing);
                    }
                }
            }
            br.close();
        } catch (Exception e) {}
    }

    
    private Borrowing parseBorrowing(String s) {
        String[] a = s.split("<N/>");
        if (a.length < 4) return null;
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy.MM.dd");
        LocalDate start = LocalDate.parse(a[0], formatter);
        LocalDate finish = LocalDate.parse(a[1], formatter);
        int bookIndex = getBook(a[2]);
        if (bookIndex == -1) return null;
        User user = getUserByName(a[3]);
        if (user == null) return null;
        return new Borrowing(start, finish, books.get(bookIndex), user);
    }

    public void borrowBook(Borrowing brw, Book book, int bookindex) {
        borrowings.add(brw);
        books.set(bookindex, book);
        saveBorrowings();
        saveBooks();
    }

    public ArrayList<Borrowing> getBrws() {
        return borrowings;
    }
    
    public void returnBook(Borrowing b, Book book, int bookindex) {
        borrowings.remove(b);
        books.set(bookindex, book);
        saveBorrowings();
        saveBooks();
    }
}