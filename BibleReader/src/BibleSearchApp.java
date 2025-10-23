
import java.util.List;
import java.util.Scanner;

public class BibleSearchApp {
    public static void main(String[] args) {
        try {
            // Replace with the path to your XML file
            Bible bible = BibleParser.parseXML("kjv.xml");
            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.println("\nBible Search App");
                System.out.println("1. Search by verse (e.g., Genesis 1:1)");
                System.out.println("2. Search by chapter (e.g., Genesis 1)");
                System.out.println("3. Search by keyword");
                System.out.println("4. Exit");
                System.out.print("Choose an option: ");

                String choice = scanner.nextLine();

                switch (choice) {
                    case "1":
                        System.out.print("Enter verse reference (e.g., Genesis 1:1): ");
                        String verseRef = scanner.nextLine();
                        String[] parts = verseRef.split(" ");
                        if (parts.length < 2) {
                            System.out.println("Invalid format. Use: Book Chapter:Verse");
                            break;
                        }
                        String bookName = parts[0];
                        String[] refParts = parts[1].split(":");
                        if (refParts.length != 2) {
                            System.out.println("Invalid format. Use: Chapter:Verse");
                            break;
                        }
                        try {
                            int chapterNum = Integer.parseInt(refParts[0]);
                            int verseNum = Integer.parseInt(refParts[1]);
                            Verse verse = bible.findVerse(bookName, chapterNum, verseNum);
                            if (verse != null) {
                                System.out.println(bookName + " " + chapterNum + ":" + verseNum + " - " + verse.getText());
                            } else {
                                System.out.println("Verse not found.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid chapter or verse number.");
                        }
                        break;

                    case "2":
                        System.out.print("Enter chapter reference (e.g., Genesis 1): ");
                        String chapterRef = scanner.nextLine();
                        parts = chapterRef.split(" ");
                        if (parts.length != 2) {
                            System.out.println("Invalid format. Use: Book Chapter");
                            break;
                        }
                        bookName = parts[0];
                        try {
                            int chapterNum = Integer.parseInt(parts[1]);
                            Chapter chapter = bible.findChapter(bookName, chapterNum);
                            if (chapter != null) {
                                System.out.println(bookName + " Chapter " + chapterNum + ":");
                                for (Verse v : chapter.getVerses()) {
                                    System.out.println("Verse " + v.getVerseNumber() + ": " + v.getText());
                                }
                            } else {
                                System.out.println("Chapter not found.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid chapter number.");
                        }
                        break;

                    case "3":
                        System.out.print("Enter keyword: ");
                        String keyword = scanner.nextLine();
                        List<Verse> results = bible.searchByKeyword(keyword);
                        if (results.isEmpty()) {
                            System.out.println("No verses found containing '" + keyword + "'.");
                        } else {
                            System.out.println("Verses containing '" + keyword + "':");
                            for (Verse v : results) {
                                // Find book and chapter for context
                                for (Book b : bible.getBooks()) {
                                    for (Chapter c : b.getChapters()) {
                                        if (c.getVerses().contains(v)) {
                                            System.out.println(b.getName() + " " + c.getChapterNumber() + ":" + v.getVerseNumber() + " - " + v.getText());
                                        }
                                    }
                                }
                            }
                        }
                        break;

                    case "4":
                        System.out.println("Exiting...");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid option. Please choose 1, 2, 3, or 4.");
                }
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}