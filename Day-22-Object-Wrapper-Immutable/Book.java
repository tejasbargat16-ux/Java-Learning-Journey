import java.util.Objects;

public class Book {
    private final String isbn;
    private final String title;
    private final int pages;

    public Book(String isbn, String title, int pages) {
        this.isbn = isbn;
        this.title = title;
        this.pages = pages;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public int getPages() { return pages; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;                          // same reference
        if (o == null || getClass() != o.getClass()) return false;
        Book other = (Book) o;
        return pages == other.pages
                && Objects.equals(isbn, other.isbn)
                && Objects.equals(title, other.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn, title, pages);             // same fields as equals
    }

    @Override
    public String toString() {
        return "Book{isbn='" + isbn + "', title='" + title + "', pages=" + pages + "}";
    }
}
