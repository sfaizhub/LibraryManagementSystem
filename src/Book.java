public class Book {

    int id;
    String title;
    String author;
    int quantity;

    public Book(int id, String title, String author, int quantity) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.quantity = quantity;
    }

    public void displayBook() {
        System.out.println("----------------------------");
        System.out.println("Book ID      : " + id);
        System.out.println("Title        : " + title);
        System.out.println("Author       : " + author);
        System.out.println("Quantity     : " + quantity);
    }
}