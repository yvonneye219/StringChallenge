/***
 * Problem: You are given a long string containing a hidden word.
 * Write a function that finds and prints
 * the word hidden between two markers ("start" and "end").
 * Expected output: Hidden word: Hello
 */

public class C1_HiddenWordFinder {

    public static void main(String[] args) {
        C1_HiddenWordFinder c = new C1_HiddenWordFinder();
    }

    public C1_HiddenWordFinder() {
        String sentence = "This is a test startHelloend string.";
        findHiddenWord(sentence);
    }

    public void findHiddenWord(String sentence) {
        int i = 0;
        while (i < sentence.length()) {


            int start = sentence.indexOf("start", i);

            if (start == -1) {
                break;
            }

            int wordBegin = start + 5;

            int end = sentence.indexOf("end", wordBegin);

            if (end == -1) {
                break;
            }

            String hidden = sentence.substring(wordBegin, end);

            System.out.println("Hidden word: " + hidden);

            i = end + 3;
        }
    }
}