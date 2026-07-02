public class Issue {

    int bookId;
    int studentId;
    String issueDate;
    String returnDate;

    public Issue(int bookId, int studentId, String issueDate, String returnDate) {
        this.bookId = bookId;
        this.studentId = studentId;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
    }

    public void displayIssue() {
        System.out.println("----------------------------");
        System.out.println("Book ID    : " + bookId);
        System.out.println("Student ID : " + studentId);
        System.out.println("Issue Date : " + issueDate);
        System.out.println("Return Date: " + returnDate);
    }
}