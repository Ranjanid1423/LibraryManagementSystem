package service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import model.Book;
import model.IssueRecord;
import model.Student;

public class LibraryService
       implements LibraryServiceInterface {

    private ArrayList<Book> books =
            new ArrayList<>();

    private Map<Integer, IssueRecord>
            issuedBooks = new HashMap<>();


    // ADD BOOK
    @Override
    public void addBook(int id,
                        String title,
                        String author) {

        Book book =
                new Book(id, title, author);

        books.add(book);

        System.out.println(
                "Book Added Successfully");
    }


    // SHOW BOOKS
    @Override
    public void showBooks() {

        System.out.println(
                "\n===== BOOK LIST =====");

        for(Book b : books) {

            System.out.println(
                    b.getId() + " - " +
                    b.getTitle() + " - " +
                    b.getAuthor());
        }
    }


    // SEARCH BOOK
    @Override
    public void searchBook(String title) {

        boolean found = false;

        for(Book b : books) {

            if(b.getTitle()
                    .equalsIgnoreCase(title)) {

                System.out.println(
                        "Book Found : "
                        + b.getTitle());

                found = true;
            }
        }

        if(!found) {

            System.out.println(
                    "Book Not Found");
        }
    }


    // ISSUE BOOK
    @Override
    public void issueBook(int bookId,
                          int studentId,
                          String studentName) {

        for(Book b : books) {

            if(b.getId() == bookId) {

                if(b.isIssued()) {

                    System.out.println(
                            "Book Already Issued");

                    return;
                }

                Student student =
                        new Student(studentId,
                                    studentName);

                IssueRecord record =
                        new IssueRecord(
                                student,
                                b,
                                LocalDate.now());

                issuedBooks.put(bookId,
                                record);

                b.setIssued(true);

                System.out.println(
                        "Book Issued Successfully");

                return;
            }
        }

        System.out.println(
                "Book ID Not Found");
    }


    // RETURN BOOK
    @Override
    public void returnBook(int bookId) {

        IssueRecord record =
                issuedBooks.get(bookId);

        if(record == null) {

            System.out.println(
                    "No Record Found");

            return;
        }

        LocalDate issueDate =
                record.getIssueDate();

        LocalDate returnDate =
                LocalDate.now();

        long days =
                ChronoUnit.DAYS.between(
                        issueDate,
                        returnDate);

        double fine = 0;

        if(days > 7) {

            fine = (days - 7) * 10;
        }

        record.getBook()
              .setIssued(false);

        issuedBooks.remove(bookId);

        System.out.println(
                "Book Returned Successfully");

        System.out.println(
                "Fine Amount : " + fine);
    }
}
