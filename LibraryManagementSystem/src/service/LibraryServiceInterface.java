package service;

public interface LibraryServiceInterface {

    void addBook(int id,
                 String title,
                 String author);

    void showBooks();

    void searchBook(String title);

    void issueBook(int bookId,
                   int studentId,
                   String studentName);

    void returnBook(int bookId);
}
