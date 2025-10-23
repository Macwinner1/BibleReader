import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

class BibleParser {
    public static Bible parseXML(String filePath) throws Exception {
        Bible bible = new Bible();
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new File(filePath));
        doc.getDocumentElement().normalize();

        NodeList bookNodes = doc.getElementsByTagName("BIBLEBOOK");
        for (int i = 0; i < bookNodes.getLength(); i++) {
            Element bookElement = (Element) bookNodes.item(i);
            int bookNumber = Integer.parseInt(bookElement.getAttribute("bnumber"));
            String bookName = bookElement.getAttribute("bname");
            String shortName = bookElement.getAttribute("bsname");

            Book book = new Book(bookNumber, bookName, shortName);

            NodeList chapterNodes = bookElement.getElementsByTagName("CHAPTER");
            for (int j = 0; j < chapterNodes.getLength(); j++) {
                Element chapterElement = (Element) chapterNodes.item(j);
                int chapterNumber = Integer.parseInt(chapterElement.getAttribute("cnumber"));
                Chapter chapter = new Chapter(chapterNumber);

                NodeList verseNodes = chapterElement.getElementsByTagName("VERS");
                for (int k = 0; k < verseNodes.getLength(); k++) {
                    Element verseElement = (Element) verseNodes.item(k);
                    int verseNumber = Integer.parseInt(verseElement.getAttribute("vnumber"));
                    String text = verseElement.getTextContent().trim();
                    Verse verse = new Verse(verseNumber, text);
                    chapter.addVerse(verse);
                }
                book.addChapter(chapter);
            }
            bible.addBook(book);
        }
        return bible;
    }
}
