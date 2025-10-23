
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Chapter {
    private final int chapterNumber;
    private final List<Verse> verses;

    public Chapter(int chapterNumber) {
        this.chapterNumber = chapterNumber;
        this.verses = new ArrayList<>();
    }

    public void addVerse(Verse verse) {
        verses.add(verse);
    }

    public int getChapterNumber() {
        return chapterNumber;
    }

    public List<Verse> getVerses() {
        return verses;
    }

    @Override
    public String toString() {
        return "Chapter " + chapterNumber + ":\n" + verses.stream()
                .map(Verse::toString)
                .collect(Collectors.joining("\n"));
    }
}
