package software.ulpgc.kata2.domain;

public class Book {
    private final String title;
    private final String author;
    private final String category;
    private final int pages;

    public Book(String title, String author, String category, int pages) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be null or blank");
        }
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author must not be null or blank");
        }
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category must not be null or blank");
        }
        if (pages <= 0) {
            throw new IllegalArgumentException("Pages must be greater than zero");
        }
        this.title = title.trim();
        this.author = author.trim();
        this.category = category.trim();
        this.pages = pages;
    }

    public String title() {
        return title;
    }

    public String author() {
        return author;
    }

    public String category() {
        return category;
    }

    public int pages() {
        return pages;
    }
}