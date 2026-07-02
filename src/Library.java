import java.util.ArrayList;

public class Library {

    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Student> students = new ArrayList<>();
    ArrayList<Issue> issues = new ArrayList<>();

    // ================= BOOK =================

    public void addBook(Book book) {

        for (Book b : books) {
            if (b.id == book.id) {
                System.out.println("\n❌ Book ID Already Exists.");
                return;
            }
        }

        books.add(book);
        System.out.println("\n✅ Book Added Successfully.");
    }

    public void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("\n❌ No Books Available.");
            return;
        }

        System.out.println("\n===== BOOK LIST =====");

        for (Book book : books) {
            book.displayBook();
        }
    }

    public void searchBook(int id) {

        for (Book book : books) {
            if (book.id == id) {
                System.out.println("\n✅ Book Found");
                book.displayBook();
                return;
            }
        }

        System.out.println("\n❌ Book Not Found.");
    }

    public void updateBook(int id, String title, String author, int quantity) {

        for (Book book : books) {
            if (book.id == id) {

                book.title = title;
                book.author = author;
                book.quantity = quantity;

                System.out.println("\n✅ Book Updated Successfully.");
                return;
            }
        }

        System.out.println("\n❌ Book Not Found.");
    }

    public void deleteBook(int id) {

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).id == id) {
                books.remove(i);
                System.out.println("\n✅ Book Deleted Successfully.");
                return;
            }
        }

        System.out.println("\n❌ Book Not Found.");
    }

    // ================= STUDENT =================

    public void addStudent(Student student) {

        for (Student s : students) {
            if (s.id == student.id) {
                System.out.println("\n❌ Student ID Already Exists.");
                return;
            }
        }

        students.add(student);
        System.out.println("\n✅ Student Added Successfully.");
    }

    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("\n❌ No Students Available.");
            return;
        }

        System.out.println("\n===== STUDENT LIST =====");

        for (Student student : students) {
            student.displayStudent();
        }
    }

    public void searchStudent(int id) {

        for (Student student : students) {
            if (student.id == id) {
                System.out.println("\n✅ Student Found");
                student.displayStudent();
                return;
            }
        }

        System.out.println("\n❌ Student Not Found.");
    }

    public void updateStudent(int id, String name, String phone) {

        for (Student student : students) {
            if (student.id == id) {

                student.name = name;
                student.phone = phone;

                System.out.println("\n✅ Student Updated Successfully.");
                return;
            }
        }

        System.out.println("\n❌ Student Not Found.");
    }

    public void deleteStudent(int id) {

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).id == id) {
                students.remove(i);
                System.out.println("\n✅ Student Deleted Successfully.");
                return;
            }
        }

        System.out.println("\n❌ Student Not Found.");
    }

    // ================= ISSUE BOOK =================

    public void issueBook(int bookId, int studentId, String issueDate, String returnDate) {

        Book foundBook = null;
        Student foundStudent = null;

        for (Book b : books) {
            if (b.id == bookId) {
                foundBook = b;
                break;
            }
        }

        for (Student s : students) {
            if (s.id == studentId) {
                foundStudent = s;
                break;
            }
        }

        if (foundBook == null) {
            System.out.println("\n❌ Book Not Found.");
            return;
        }

        if (foundStudent == null) {
            System.out.println("\n❌ Student Not Found.");
            return;
        }

        if (foundBook.quantity <= 0) {
            System.out.println("\n❌ Book Not Available.");
            return;
        }

        issues.add(new Issue(bookId, studentId, returnDate, returnDate));
        foundBook.quantity--;

        System.out.println("\n✅ Book Issued Successfully.");
    }

    // ================= RETURN BOOK =================

    public void returnBook(int bookId, int studentId) {

        for (Issue i : issues) {

            if (i.bookId == bookId && i.studentId == studentId) {

                for (Book b : books) {
                    if (b.id == bookId) {
                        b.quantity++;
                        break;
                    }
                }

                issues.remove(i);
                System.out.println("\n✅ Book Returned Successfully.");
                return;
            }
        }

        System.out.println("\n❌ Issue Record Not Found.");
    }

    // ================= VIEW ISSUED =================

    public void viewIssuedBooks() {

        if (issues.isEmpty()) {
            System.out.println("\n❌ No Books Issued.");
            return;
        }

        System.out.println("\n===== ISSUED BOOKS =====");

        for (Issue i : issues) {
            i.displayIssue();
        }
    }
}