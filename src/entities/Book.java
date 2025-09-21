package entities;

public class Book {
    private int id;
    private String title;
    private String author;
    private String isbn;
    private String category;
    private boolean available = true;
    private String borrowedBy = null;

    public Book() {}

    public Book(int id, String title, String author, String isbn, String category) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.category = category;
        this.available = true;
        this.borrowedBy = null;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public String getCategory() { return category; }
    public boolean isAvailable() { return available; }
    public String getBorrowedBy() { return borrowedBy; }

    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setCategory(String category) { this.category = category; }
    public void setAvailable(boolean available) { this.available = available; }
    public void setBorrowedBy(String borrowedBy) { this.borrowedBy = borrowedBy; }

    @Override
    public String toString() {
        String status = available ? "Disponible" : ("Emprunté par " + borrowedBy);
        return String.format("#%d | %s — %s | ISBN: %s | Cat: %s | %s",
                id, title, author, isbn, category, status);
    }
}
