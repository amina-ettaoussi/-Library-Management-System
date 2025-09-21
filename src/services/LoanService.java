package services;

import entities.Book;
import entities.Member;

import java.util.List;

public class LoanService {
    private final LibraryService lib;

    public LoanService(LibraryService lib) { this.lib = lib; }

    public boolean borrowBook(String isbn, String memberEmail) {
        boolean ok = lib.markBorrow(isbn, memberEmail);
        if (ok) {
            Book b = lib.findBookByIsbn(isbn);
            Member m = lib.findMemberByEmail(memberEmail);
            System.out.println("Emprunt: " + b.getTitle() + " → " + m.getEmail());
        } else {
            System.out.println("Emprunt impossible ");
        }
        return ok;
    }

    public boolean returnBook(String isbn, String memberEmail) {
        boolean ok = lib.markReturn(isbn, memberEmail);
        if (ok) {
            Book b = lib.findBookByIsbn(isbn);
            Member m = lib.findMemberByEmail(memberEmail);
            System.out.println("Retour: " + b.getTitle() + " ← " + m.getEmail());
        } else {
            System.out.println("Retour impossible .");
        }
        return ok;
    }

    public void showBorrowed(String memberEmail) {
        List<Book> list = lib.listBorrowedBy(memberEmail);
        if (list.isEmpty()) System.out.println("Aucun emprunt pour: " + memberEmail);
        else {
            System.out.println("Emprunts de " + memberEmail + " —");
            for (Book b : list) System.out.println(b);
        }
    }
}

