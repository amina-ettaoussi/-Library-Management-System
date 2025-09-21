

import entities.Book;
import entities.Member;
import services.LibraryService;
import services.LoanService;

import java.util.List;
import java.util.Scanner;

public class LibraryApp {
    private final LibraryService libraryService = new LibraryService();
    private final LoanService loanService = new LoanService(libraryService);
    private final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        new LibraryApp().run();
    }

    private void run() {

        int choice;
        do {
            printMenu();
            choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> addBookUI();
                case 2 -> removeBookUI();
                case 3 -> searchBookUI();
                case 4 -> listBooksUI();
                case 5 -> registerMemberUI();
                case 6 -> listMembersUI();
                case 7 -> borrowUI();
                case 8 -> returnUI();
                case 9 -> showBorrowedUI();
                case 10 -> saveAllUI();
                case 11 -> loadAllUI();
                case 0 -> System.out.println("Bye");
                default -> System.out.println("Invalid choice");
            }
            System.out.println();
        } while (choice != 0);
    }

    private void printMenu() {
        System.out.println("===== Library (Simple) =====");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. Search Book");
        System.out.println("4. List Books");
        System.out.println("5. Register Member");
        System.out.println("6. List Members");
        System.out.println("7. Borrow Book");
        System.out.println("8. Return Book");
        System.out.println("9. Show Borrowed Books (by member)");
        System.out.println("10. Save (CSV)");
        System.out.println("11. Load (CSV)");
        System.out.println("0. Exit");
        System.out.println("============================");
    }

    private void addBookUI() {
        System.out.println("Add Book");
        String t = readLine("Title: ");
        String a = readLine("Author: ");
        String i = readLine("ISBN (unique): ");

        String c = readLine("Category: ");
        Book b = libraryService.addBook(t, a, i, c);
        if (b != null) System.out.println("Added: " + b);
    }

    private void removeBookUI() {
        System.out.println("Remove Book");
        String i = readLine("ISBN: ");
        boolean ok = libraryService.removeBook(i);
        System.out.println(ok ? "Removed." : "Not found or borrowed.");
    }

    private void searchBookUI() {
        System.out.println("Search Book");
        String kw = readLine("Keyword (title/author/ISBN): ");
        List<Book> res = libraryService.searchBooks(kw);
        if (res.isEmpty()) System.out.println("(no results)");
        else for (Book b : res) System.out.println(b);
    }

    private void listBooksUI() {
        System.out.println("Books");
        List<Book> list = libraryService.listBooks();
        if (list.isEmpty()) System.out.println("(empty)");
        else for (Book b : list) System.out.println(b);
    }

    private void registerMemberUI() {
        System.out.println("Register Member");
        String n = readLine("Name: ");
        String e = readLine("Email: ");
        Member m = libraryService.registerMember(n, e);
        if (m != null) System.out.println("Member: " + m);
    }

    private void listMembersUI() {
        System.out.println("Members");
        List<Member> list = libraryService.listMembers();
        if (list.isEmpty()) System.out.println("(empty)");
        else for (Member m : list) System.out.println(m);
    }

    private void borrowUI() {
        System.out.println("Borrow");
        String i = readLine("ISBN: ");
        String e = readLine("Member email: ");
        loanService.borrowBook(i, e);
    }

    private void returnUI() {
        System.out.println("Return");
        String i = readLine("ISBN: ");
        String e = readLine("Member email: ");
        loanService.returnBook(i, e);
    }

    private void showBorrowedUI() {
        String e = readLine("Member email: ");
        loanService.showBorrowed(e);
    }

    private void saveAllUI() {
        libraryService.saveAll();
        System.out.println("💾 Saved to data/*.csv");
    }

    private void loadAllUI() {
        libraryService.loadAll();
        System.out.println("📂 Loaded from data/*.csv");
    }

    // ===== helpers =====
    private String readLine(String msg) {
        System.out.print(msg);
        return in.nextLine().trim();
    }

    private int readInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a number!");
            }
        }
    }
}
