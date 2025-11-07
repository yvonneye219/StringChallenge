import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class C2_HiddenWordHardMode {

    public static void main(String[] args) {
        new C2_HiddenWordHardMode();
    }

    public C2_HiddenWordHardMode() {
        findHiddenLyrics("hidden_lyrics.txt");
    }

    public void findHiddenLyrics(String fileName) {
        try {
            File file = new File(fileName);
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                int start = line.indexOf("*");
                int end = line.indexOf("~", start + 1);

                while (start != -1 && end != -1) {
                    String hidden = line.substring(start + 1, end);
                    System.out.println(hidden);

                    start = line.indexOf("*", end + 1);
                    end = line.indexOf("~", start + 1);
                }
            }

            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("An error occurred: " + e.getMessage());
            System.out.println("Looking in: " + System.getProperty("user.dir"));
        }
    }
}
