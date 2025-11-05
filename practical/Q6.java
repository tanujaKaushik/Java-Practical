class Book {
    String title, author;

    Book(String title) {
        this(title, "Unknown");
    }

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
}

// class EBook extends Book {
class Q6 extends Book {
    double size;

    // EBook(String title) {
    Q6(String title) {
        this(title, "Unknown", 0.0);
    }

    Q6(String title, String author, double size) {
    // EBook(String title, String author, double size) {
        super(title, author);
        this.size = size;
    }

    void show() {
        System.out.println(title + " by " + author + " [" + size + "MB]");
    }

    public static void main(String[] args) {
        new Q6("Advanced Java", "John Doe", 2.5).show();
        // new EBook("Advanced Java", "John Doe", 2.5).show();
        // new EBook("Java Basics").show();
        new Q6("Java Basics").show();
    }
}
