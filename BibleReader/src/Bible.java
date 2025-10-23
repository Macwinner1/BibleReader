
import java.util.ArrayList;
import java.util.List;

class Bible {
    private final List<Book> books;

    public Bible() {
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public List<Book> getBooks() {
        return books;
    }

    // Search by verse reference (e.g., "Genesis 1:1")
    public Verse findVerse(String bookName, int chapterNumber, int verseNumber) {
        Book book = books.stream()
                .filter(b -> b.getName().equalsIgnoreCase(bookName) || b.getShortName().equalsIgnoreCase(bookName))
                .findFirst()
                .orElse(null);
        if (book == null) return null;

        Chapter chapter = book.getChapters().stream()
                .filter(c -> c.getChapterNumber() == chapterNumber)
                .findFirst()
                .orElse(null);
        if (chapter == null) return null;

        return chapter.getVerses().stream()
                .filter(v -> v.getVerseNumber() == verseNumber)
                .findFirst()
                .orElse(null);
    }

    // Search by chapter (e.g., "Genesis 1")
    public Chapter findChapter(String bookName, int chapterNumber) {
        Book book = books.stream()
                .filter(b -> b.getName().equalsIgnoreCase(bookName) || b.getShortName().equalsIgnoreCase(bookName))
                .findFirst()
                .orElse(null);
        if (book == null) return null;

        return book.getChapters().stream()
                .filter(c -> c.getChapterNumber() == chapterNumber)
                .findFirst()
                .orElse(null);
    }

    // Search by keyword (case-insensitive)
    public List<Verse> searchByKeyword(String keyword) {
        List<Verse> results = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();

        for (Book book : books) {
            for (Chapter chapter : book.getChapters()) {
                for (Verse verse : chapter.getVerses()) {
                    if (verse.getText().toLowerCase().contains(lowerKeyword)) {
                        results.add(verse);
                    }
                }
            }
        }
        return results;
    }
}
