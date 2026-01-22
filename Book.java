
public class Book {

    static int totalNoOfBooks;
    String author;
    String title;
    String isbn;
    boolean isBorrow;

    static {
        totalNoOfBooks = 0;
    }

    {
        totalNoOfBooks++;
    }

    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    Book(String isbn) {
        this(isbn, "Unknown", "Unknown");
    }

    static int getTotalNoOfBooks() {
        return totalNoOfBooks;
    }

    void borrowBook() {
        if (isBorrow) {
            System.out.println("The Book is Already Borrowed!!");

        } else {
            this.isBorrow = true;
            System.out.println("Enjoy " + title);
        }
    }

    void returnbook() {
        if (isBorrow) {
            this.isBorrow = false;
            System.out.println("Hope You Enjoy the Book!!");
        } else {
            System.out.println("The Book is Already in Library");
        }

    }

    public static void main(String[] args) {
        Book designOfThings = new Book("1", "Design", "Author");
        Book free = new Book("2");
        System.out.println(getTotalNoOfBooks());
        designOfThings.borrowBook();
        free.borrowBook();
        designOfThings.borrowBook();
        designOfThings.returnbook();
        designOfThings.returnbook();
    }

}
