class Book {
    String title;
    String author;
    double price;

    // Default constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0;
    }

    // Constructor 1: title & author
    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    // Constructor 2: all fields
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void display() {
        System.out.println(title + " - " + author + " - " + price);
    }
}

public class BookMain {
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book("Java", "James Gosling");
        Book b3 = new Book("C++", "Stroustrup", 499);

        b1.display();
        b2.display();
        b3.display();
    }
}
