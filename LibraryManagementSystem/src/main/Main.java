package main;

import java.util.Scanner;

import service.LibraryService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LibraryService service =
                new LibraryService();

        while(true) {

            System.out.println(
             "\n===== LIBRARY MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Book");
            System.out.println("2. Show Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");

            System.out.print(
                    "Enter Choice : ");

            int choice;

            try {

                choice =
                        Integer.parseInt(
                                sc.nextLine());

            } catch(Exception e) {

                System.out.println(
                        "Invalid Input");

                continue;
            }


            // ADD BOOK
            if(choice == 1) {

                try {

                    System.out.print(
                            "Enter Book ID : ");

                    int id =
                            Integer.parseInt(
                                    sc.nextLine());

                    System.out.print(
                            "Enter Book Title : ");

                    String title =
                            sc.nextLine();

                    System.out.print(
                            "Enter Author Name : ");

                    String author =
                            sc.nextLine();

                    service.addBook(
                            id,
                            title,
                            author);

                } catch(Exception e) {

                    System.out.println(
                            "Invalid Input");
                }
            }


            // SHOW BOOKS
            else if(choice == 2) {

                service.showBooks();
            }


            // SEARCH BOOK
            else if(choice == 3) {

                System.out.print(
                        "Enter Book Title : ");

                String title =
                        sc.nextLine();

                service.searchBook(title);
            }


            // ISSUE BOOK
            else if(choice == 4) {

                try {

                    System.out.print(
                            "Enter Book ID : ");

                    int bookId =
                            Integer.parseInt(
                                    sc.nextLine());

                    System.out.print(
                            "Enter Student ID : ");

                    int studentId =
                            Integer.parseInt(
                                    sc.nextLine());

                    System.out.print(
                            "Enter Student Name : ");

                    String studentName =
                            sc.nextLine();

                    service.issueBook(
                            bookId,
                            studentId,
                            studentName);

                } catch(Exception e) {

                    System.out.println(
                            "Invalid Input");
                }
            }


            // RETURN BOOK
            else if(choice == 5) {

                try {

                    System.out.print(
                            "Enter Book ID : ");

                    int bookId =
                            Integer.parseInt(
                                    sc.nextLine());

                    service.returnBook(bookId);

                } catch(Exception e) {

                    System.out.println(
                            "Invalid Input");
                }
            }


            // EXIT
            else if(choice == 6) {

                System.out.println(
                        "Thank You");

                break;
            }


            // INVALID MENU
            else {

                System.out.println(
                        "Invalid Choice");
            }
        }

        sc.close();
    }
}
