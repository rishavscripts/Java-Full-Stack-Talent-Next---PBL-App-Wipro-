
import java.util.*;
class Author{
    private String name;
    private String email;
    private char gender;
    Author(String name, String email, char gender){
        this.name=name;
        this.email=email;
        this.gender=gender;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public char getGender() {
        return gender;
    }
    public void setGender(char gender) {
        this.gender = gender;
    }
    
}

class Book{
    private String name;
    private Author author;
    private double price;
    private int qtyInStock;
    public Book(String name, Author author, double price, int qtyInStock) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.qtyInStock = qtyInStock;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Author getAuthor() {
        return author;
    }
    public void setAuthor(Author author) {
        this.author = author;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public int getQtyInStock() {
        return qtyInStock;
    }
    public void setQtyInStock(int qtyInStock) {
        this.qtyInStock = qtyInStock;
    }
    
}
public class Problem {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Author author = new Author("Saranjit Chakraborty", "saranjitchaks@gmail.com", 'm');
        Book book = new Book("Adamya", author, 500, 7);
        System.out.println("Book Details");
        System.out.println(book.getName());
        System.out.println(book.getAuthor().getName()+" "+book.getAuthor().getEmail()+" "+book.getAuthor().getGender());
        System.out.println(book.getPrice());
        System.out.println(book.getPrice());
    }
}
