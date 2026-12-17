class Book {
    static int totalBooks = 0;

    // Static block: runs once when the class is first used
    static {
        System.out.println("Library system is ready for operation.");
        System.out.println("-----------------------------");
    }

    String isbn;
    String title;
    String author;

    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        totalBooks++;
    }

    static int getTotalBooks() {
        return totalBooks;
    }

    void display() {
        System.out.println("ISBN  : " + isbn);
        System.out.println("Title : " + title);
        System.out.println("Author: " + author);
    }
}

public class Library {
    public static void main(String[] args) {
        // Message appears before this line, because the class loads when first used
        System.out.println("Books before adding: " + Book.getTotalBooks());

        Book b1 = new Book("978-01", "Java Basics", "James Gosling");
        Book b2 = new Book("978-02", "Data Structures", "Mark Allen");
        Book b3 = new Book("978-03", "Operating Systems", "Galvin");

        b1.display();
        b2.display();
        b3.display();

        System.out.println("Total books: " + Book.getTotalBooks());
    }
}