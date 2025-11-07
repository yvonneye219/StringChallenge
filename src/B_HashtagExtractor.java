/***
 * Problem: In social media, hashtags always start with the "#" symbol.
 * Write a method that extracts and prints all the hashtags from a given string.
 * Expected output: Hashtag: #coding, Hashtag: #Java
 */

public class B_HashtagExtractor {

    public static void main(String[] args) {
        B_HashtagExtractor b = new B_HashtagExtractor();
    }

    public B_HashtagExtractor() {
        String post = "I love #coding and #Java!";
        extractHashtags(post);
    }

    public void extractHashtags(String post) {
        int index = 0;
        while (index < post.length()) {
            int start = post.indexOf('#', index); // find next #
            if (start == -1) break;

            int end = start + 1;
            while (end < post.length() && Character.isLetterOrDigit(post.charAt(end))) {
                end++;
            }

            String hashtag = post.substring(start, end);
            System.out.println("Hashtag: " + hashtag);

            index = end;
        }
    }

}