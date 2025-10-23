public class Verse {
        private final int verseNumber;
        private final String text;

        public Verse(int verseNumber, String text) {
            this.verseNumber = verseNumber;
            this.text = text;
        }

        public int getVerseNumber() {
            return verseNumber;
        }

        public String getText() {
            return text;
        }

        @Override
        public String toString() {
            return "Verse " + verseNumber + ": " + text;
        }

}
