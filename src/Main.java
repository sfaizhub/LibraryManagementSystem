import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        int choice;

        do {

            System.out.println("\n========= LIBRARY MENU =========");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");

            System.out.println("\n----- STUDENT -----");
            System.out.println("6. Add Student");
            System.out.println("7. View Students");
            System.out.println("8. Search Student");
            System.out.println("9. Update Student");
            System.out.println("10. Delete Student");

            System.out.println("\n----- ISSUE SYSTEM -----");
            System.out.println("11. Issue Book");
            System.out.println("12. View Issued Books");
            System.out.println("13. Return Book");

            System.out.println("0. Exit");

            System.out.print("\nEnter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Book ID: ");
                    int bId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    lib.addBook(new Book(bId, title, author, qty));
                    break;

                case 2:
                    lib.viewBooks();
                    break;

                case 3:
                    System.out.print("Book ID: ");
                    lib.searchBook(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Book ID: ");
                    int ubId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Title: ");
                    String nTitle = sc.nextLine();

                    System.out.print("New Author: ");
                    String nAuthor = sc.nextLine();

                    System.out.print("New Quantity: ");
                    int nQty = sc.nextInt();

                    lib.updateBook(ubId, nTitle, nAuthor, nQty);
                    break;

                case 5:
                    System.out.print("Book ID: ");
                    lib.deleteBook(sc.nextInt());
                    break;

                case 6:
                    System.out.print("Student ID: ");
                    int sId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    lib.addStudent(new Student(sId, name, phone));
                    break;

                case 7:
                    lib.viewStudents();
                    break;

                case 8:
                    System.out.print("Student ID: ");
                    lib.searchStudent(sc.nextInt());
                    break;

                case 9:
                    System.out.print("Student ID: ");
                    int usId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    String nName = sc.nextLine();

                    System.out.print("New Phone: ");
                    String nPhone = sc.nextLine();

                    lib.updateStudent(usId, nName, nPhone);
                    break;

                case 10:
                    System.out.print("Student ID: ");
                    lib.deleteStudent(sc.nextInt());
                    break;

                case 11:
                    System.out.print("Book ID: ");
                    int bookId = sc.nextInt();

                    System.out.print("Student ID: ");
                    int studentId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Issue Date: ");
                    String issueDate = sc.nextLine();

                    System.out.print("Return Date: ");
                    String returnDate = sc.nextLine();

                    lib.issueBook(bookId, studentId, issueDate, returnDate);
                    break;

                case 12:
                    lib.viewIssuedBooks();
                    break;

                case 13:
                    System.out.print("Book ID: ");
                    int rBook = sc.nextInt();

                    System.out.print("Student ID: ");
                    int rStudent = sc.nextInt();

                    lib.returnBook(rBook, rStudent);
                    break;

                case 0:
                    System.out.println("Exiting... Bye 👋");
                    break;

                default:
                    System.out.println("❌ Invalid Choice");
            }

        } while (choice != 0);

        sc.close();
    }
}