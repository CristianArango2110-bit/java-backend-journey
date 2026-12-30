public class Book {
    private String title;
    private String author;
    private boolean available;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public void borrow() {
        if (available) {
            available = false;
            System.out.println("You have borrowed the book: " + title);
        } else {
            System.out.println("Sorry, the book is not available.");
        }
    }

    public void returnBook() {
        if (!available) {
            available = true;
            System.out.println("You have returned the book: " + title);
        } else {
            System.out.println("This book was not borrowed.");
        }
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    @Override
    public String toString() {
        return title + " by " + author;
    }

    public static void main(String[] args) {
        Book book = new Book("El principito", "Antoine de Saint-Exupéry");
        System.out.println("Book created");
        book.borrow();
        book.borrow();
        book.returnBook();
        book.returnBook();

    }

}
