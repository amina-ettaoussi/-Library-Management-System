package utils;

import entities.Book;
import entities.Member;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private static final String DIR = "data";
    private static final String BOOKS = DIR + File.separator + "books.csv";
    private static final String MEMBERS = DIR + File.separator + "members.csv";

    private static void ensureDir() {
        File d = new File(DIR);
        if (!d.exists()) d.mkdirs();
    }
    public static void saveBooks(List<Book> books) {
        ensureDir();
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(BOOKS), StandardCharsets.UTF_8))) {
            pw.println("id;title;author;isbn;category;available;borrowedBy");
            for (Book b : books) {
                pw.printf("%d;%s;%s;%s;%s;%s;%s%n",
                        b.getId(),
                        nz(b.getTitle()),
                        nz(b.getAuthor()),
                        nz(b.getIsbn()),
                        nz(b.getCategory()),
                        b.isAvailable() ? "true" : "false",
                        nz(b.getBorrowedBy())
                );
            }
        } catch (IOException e) {
            System.out.println("Failed to save books: " + e.getMessage());
        }
    }
    public static List<Book> loadBooks() {
        ensureDir();
        List<Book> list = new ArrayList<>();
        File f = new File(BOOKS);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8))) {
            String line;
            boolean first = true;
            while ((line = br.readLine()) != null) {
                if (first) { first = false; continue; } // skip header
                if (line.isBlank()) continue;
                String[] c = line.split(";", -1);
                Book b = new Book();
                b.setId(parseInt(c[0]));
                b.setTitle(c[1]);
                b.setAuthor(c[2]);
                b.setIsbn(c[3]);
                b.setCategory(c[4]);
                b.setAvailable("true".equalsIgnoreCase(c[5]));
                b.setBorrowedBy(c[6].isBlank() ? null : c[6].toLowerCase());
                list.add(b);
            }
        } catch (IOException e) {
            System.out.println("Failed to load books: " + e.getMessage());
        }
        return list;
    }
    public static void saveMembers(List<Member> members) {
        ensureDir();
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(MEMBERS), StandardCharsets.UTF_8))) {
            pw.println("id;name;email");
            for (Member m : members) {
                pw.printf("%d;%s;%s%n",
                        m.getId(),
                        nz(m.getName()),
                        nz(m.getEmail())
                );
            }
        } catch (IOException e) {
            System.out.println("Failed to save members: " + e.getMessage());
        }
    }
    public static List<Member> loadMembers() {
        ensureDir();
        List<Member> list = new ArrayList<>();
        File f = new File(MEMBERS);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8))) {
            String line;
            boolean first = true;
            while ((line = br.readLine()) != null) {
                if (first) { first = false; continue; }
                if (line.isBlank()) continue;
                String[] c = line.split(";", -1);
                Member m = new Member();
                m.setId(parseInt(c[0]));
                m.setName(c[1]);
                m.setEmail(c[2]);
                list.add(m);
            }
        } catch (IOException e) {
            System.out.println("Failed to load members: " + e.getMessage());
        }
        return list;
    }

    private static String nz(String s) { return s == null ? "" : s; }
    private static int parseInt(String s) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return 0; }
    }
}
