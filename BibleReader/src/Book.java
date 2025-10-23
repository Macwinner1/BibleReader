
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Book {
    private final int bookNumber;
    private final String name;
    private final String shortName;
    private final List<Chapter> chapters;

    public Book(int bookNumber, String name, String shortName) {
        this.bookNumber = bookNumber;
        this.name = name;
        this.shortName = shortName;
        this.chapters = new ArrayList<>();
    }

    public void addChapter(Chapter chapter) {
        chapters.add(chapter);
    }

    public int getBookNumber() {
        return bookNumber;
    }

    public String getName() {
        return name;
    }

    public String getShortName() {
        return shortName;
    }

    public List<Chapter> getChapters() {
        return chapters;
    }

    @Override
    public String toString() {
        return name + " (" + shortName + "):\n" + chapters.stream()
                .map(Chapter::toString)
                .collect(Collectors.joining("\n"));
    }
}