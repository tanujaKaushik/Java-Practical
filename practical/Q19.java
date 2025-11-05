import java.util.*;

class Book {
    int id;
    String title, author;
    boolean isIssued;

    Book(int id, String title, String author) {
        this.id = id; this.title = title; this.author = author;
    }

    public String toString() {
        return id + " | " + title + " | " + author + " | " + (isIssued ? "Issued" : "Available");
    }
}

class Member {
    int id;
    String name;

    Member(int id, String name) {
        this.id = id; this.name = name;
    }

    public String toString() {
        return id + " | " + name;
    }
}

class Library {
    List<Book> books = new ArrayList<>();
    List<Member> members = new ArrayList<>();

    void addBook(Book b) { books.add(b); System.out.println("Book added: " + b.title); }
    void addMember(Member m) { members.add(m); System.out.println("Member added: " + m.name); }

    void issueBook(int bookId) {
        for (Book b : books)
            if (b.id == bookId) {
                if (!b.isIssued) {
                    b.isIssued = true;
                    System.out.println("Book issued: " + b.title);
                } else System.out.println("Book already issued.");
                return;
            }
        System.out.println("Book not found.");
    }

    void returnBook(int bookId) {
        for (Book b : books)
            if (b.id == bookId) {
                if (b.isIssued) {
                    b.isIssued = false;
                    System.out.println("Book returned: " + b.title);
                } else System.out.println("Book was not issued.");
                return;
            }
        System.out.println("Book not found.");
    }

    void showBooks() {
        System.out.println("=== Books ===");
        books.forEach(System.out::println);
    }

    void showMembers() {
        System.out.println("=== Members ===");
        members.forEach(System.out::println);
    }
}

public class Q19 {
// public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library lib = new Library();
        Scanner sc = new Scanner(System.in);

        lib.addBook(new Book(1, "Java Basics", "John Doe"));
        lib.addBook(new Book(2, "Python Programming", "Jane Smith"));
        lib.addBook(new Book(3, "Data Structures", "Robert Martin"));
        lib.addMember(new Member(1, "Alice"));
        lib.addMember(new Member(2, "Bob"));

        while (true) {
            System.out.print("""
                \n=== Menu ===
                1. Show books
                2. Show members
                3. Issue book
                4. Return book
                5. Add book
                6. Add member
                7. Exit
                Choose: """);
            int ch = sc.nextInt(); sc.nextLine();

            switch (ch) {
                case 1 -> lib.showBooks();
                case 2 -> lib.showMembers();
                case 3 -> { System.out.print("Book ID: "); lib.issueBook(sc.nextInt()); }
                case 4 -> { System.out.print("Book ID: "); lib.returnBook(sc.nextInt()); }
                case 5 -> {
                    System.out.print("ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Title: "); String title = sc.nextLine();
                    System.out.print("Author: "); String author = sc.nextLine();
                    lib.addBook(new Book(id, title, author));
                }
                case 6 -> {
                    System.out.print("ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Name: "); String name = sc.nextLine();
                    lib.addMember(new Member(id, name));
                }
                case 7 -> { System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
