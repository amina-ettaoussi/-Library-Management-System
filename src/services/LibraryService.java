package services;

import entities.Book;
import entities.Member;
import utils.FileHandler;

import java.util.ArrayList;
import java.util.List;

public class LibraryService {
    private final List<Book> books = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();
    private int nextBookId = 1;
    private int nextMemberId = 1;


    public void loadAll() {
        books.clear();
        books.addAll(FileHandler.loadBooks());
        members.clear();
        members.addAll(FileHandler.loadMembers());
        nextBookId = 1;
        for (Book b : books) if (b.getId() >= nextBookId) nextBookId = b.getId() + 1;
        nextMemberId = 1;
        for (Member m : members) if (m.getId() >= nextMemberId) nextMemberId = m.getId() + 1;
    }

    public void saveAll() {
        FileHandler.saveBooks(books);
        FileHandler.saveMembers(members);
    }

    public Book addBook(String title, String author, String isbn, String category) {
        if (isbn == null || isbn.isBlank()) {
            System.out.println("ISBN vide.");
            return null;
        }
        if (findBookByIsbn(isbn) != null) {
            System.out.println("ISBN déjà existant.");
            return null;
        }
        Book b = new Book(nextBookId++, title, author, isbn, category);
        books.add(b);
        return b;
    }

    public boolean removeBook(String isbn) {
        Book b = findBookByIsbn(isbn);
        if (b == null) return false;
        if (!b.isAvailable()) {
            System.out.println("Livre emprunté");
            return false;
        }
        return books.remove(b);
    }

    public List<Book> searchBooks(String keyword) {
        List<Book> res = new ArrayList<>();
        if (keyword == null) keyword = "";
        String kw = keyword.toLowerCase();
        for (Book b : books) {
            boolean matchTitle = b.getTitle() != null && b.getTitle().toLowerCase().contains(kw);
            boolean matchAuthor = b.getAuthor() != null && b.getAuthor().toLowerCase().contains(kw);
            boolean matchIsbn = b.getIsbn() != null && b.getIsbn().equalsIgnoreCase(keyword);
            if (matchTitle || matchAuthor || matchIsbn) res.add(b);
        }
        return res;
    }

    public List<Book> listBooks() { return books; }

    public Book findBookByIsbn(String isbn) {
        if (isbn == null) return null;
        for (Book b : books) if (isbn.equalsIgnoreCase(b.getIsbn())) return b;
        return null;
    }

    public Member registerMember(String name, String email) {
        String em = (email == null) ? null : email.toLowerCase().trim();
        if (em == null || em.isBlank()) {
            System.out.println("Email invalide.");
            return null;
        }
        if (findMemberByEmail(em) != null) {
            System.out.println("Email déjà utilisé.");
            return null;
        }
        Member m = new Member(nextMemberId++, name, em);
        members.add(m);
        return m;
    }

    public List<Member> listMembers() { return members; }

    public Member findMemberByEmail(String email) {
        if (email == null) return null;
        String em = email.toLowerCase().trim();
        for (Member m : members) if (em.equals(m.getEmail())) return m;
        return null;
    }

    public boolean markBorrow(String isbn, String memberEmail) {
        // renamed to foundedBook
        Book b = findBookByIsbn(isbn);
        Member m = findMemberByEmail(memberEmail);
        if (b == null || m == null) return false;
        if (!b.isAvailable()) return false;
        b.setAvailable(false);
        b.setBorrowedBy(m.getEmail());
        return true;
    }

    public boolean markReturn(String isbn, String memberEmail) {
        Book b = findBookByIsbn(isbn);
        Member m = findMemberByEmail(memberEmail);
        if (b == null || m == null) return false;
        if (b.isAvailable()) return false; // راه راه رجع
        if (b.getBorrowedBy() == null || !b.getBorrowedBy().equalsIgnoreCase(m.getEmail())) return false;
        b.setAvailable(true);
        b.setBorrowedBy(null);
        return true;
    }

    public List<Book> listBorrowedBy(String memberEmail) {
        List<Book> out = new ArrayList<>();
        String em = memberEmail == null ? "" : memberEmail.toLowerCase().trim();
        for (Book b : books) if (!b.isAvailable() && em.equals(b.getBorrowedBy())) out.add(b);
        return out;
    }
}
