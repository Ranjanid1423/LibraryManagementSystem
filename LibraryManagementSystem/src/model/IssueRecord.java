package model;

import java.time.LocalDate;

public class IssueRecord {

    private Student student;
    private Book book;
    private LocalDate issueDate;

    public IssueRecord(Student student,
                       Book book,
                       LocalDate issueDate) {

        this.student = student;
        this.book = book;
        this.issueDate = issueDate;
    }

    public Student getStudent() {
        return student;
    }

    public Book getBook() {
        return book;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }
}
