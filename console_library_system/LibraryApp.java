package oops;

import java.util.ArrayList;
import java.util.Scanner;

public class LibraryApp {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Book> books = new ArrayList<>();
    static ArrayList<Member> members = new ArrayList<>();

    public static void main(String[] args) {

        books.add(new Book(0, "Clean Code"));
        books.add(new Book(1, "Effective Java"));
        books.add(new Book(2, "Design Patterns"));

        while (true) {
            System.out.println("\n---- LIBRARY SYSTEM ----");
            System.out.println("1. Register Member");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                continue;
            }

            switch (choice) {
                case 1 ->
                    registerMember();
                case 2 ->
                    login();
                case 3 -> {
                    System.out.println("Goodbye");
                    return;
                }
            }
        }
    }

    static void registerMember() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();

        if (!name.matches("[a-zA-Z ]+")) {
            System.out.println("Invalid name");
            return;
        }

        int id = members.size();
        members.add(new Member(id, name));
        System.out.println("Member registered. ID: " + id);
    }

    static void login() {
        System.out.print("Enter Member ID: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            return;
        }

        if (id < 0 || id >= members.size()) {
            System.out.println("Invalid member");
            return;
        }

        Member member = members.get(id);
        System.out.println("Welcome " + member.getName());

        while (true) {
            System.out.println("\n1. View Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. My Books");
            System.out.println("5. Logout");

            int ch;
            try {
                ch = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                continue;
            }

            switch (ch) {
                case 1 ->
                    viewBooks();
                case 2 ->
                    borrowBook(member);
                case 3 ->
                    returnBook(member);
                case 4 ->
                    viewMyBooks(member);
                case 5 -> {
                    System.out.println("Logged out");
                    return;
                }
            }
        }
    }

    static void viewBooks() {
        for (Book b : books) {
            System.out.println(
                    b.getBookId() + " | " + b.getTitle()
                    + " | " + (b.isIssued() ? "Issued" : "Available")
            );
        }
    }

    static void borrowBook(Member member) {
        System.out.print("Enter Book ID: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            return;
        }

        if (id < 0 || id >= books.size()) {
            return;
        }

        Book book = books.get(id);
        if (book.isIssued()) {
            System.out.println("Book already issued");
            return;
        }

        book.issue();
        member.borrow(book);
        System.out.println("Book borrowed successfully");
    }

    static void returnBook(Member member) {
        System.out.print("Enter Book ID: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            return;
        }

        for (Book b : member.getBorrowedBooks()) {
            if (b.getBookId() == id) {
                b.returned();
                member.returnBook(b);
                System.out.println("Book returned");
                return;
            }
        }
        System.out.println("You did not borrow this book");
    }

    static void viewMyBooks(Member member) {
        System.out.println("--- My Books ---");
        for (Book b : member.getBorrowedBooks()) {
            System.out.println(b.getBookId() + " | " + b.getTitle());
        }
    }
}
