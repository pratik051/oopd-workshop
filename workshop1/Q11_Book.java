package workshop1;
public class Q11_Book {
    private String title;
    private String author;
    private int year;

    public Q11_Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Book{title='" + title + "', author='" + author + "', year=" + year + "}";
    }

    public static void main(String[] args) {
        Q11_Book book = new Q11_Book("The Alchemist", "Paulo Coelho", 1988);
        System.out.println(book);
    }
}
