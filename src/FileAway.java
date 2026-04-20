import javax.swing.JFileChooser;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileAway {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(null);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;
            try {
                Scanner scanner = new Scanner(file);
                while (scanner.hasNextLine()) {
                    String line = scanner.nextLine();
                    lineCount++;
                    String[] words = line.trim().split("\\s+");
                    // Count words
                    if (!line.trim().isEmpty()) {
                        wordCount += words.length;
                    }
                    // count char
                    charCount += line.length();
                }
                scanner.close();
                // Output
                System.out.println("Summary Report: ");
                System.out.println("File: " + file.getName());
                System.out.println("Lines: " + lineCount);
                System.out.println("Words: " + wordCount);
                System.out.println("Characters: " + charCount);
            }
            catch (FileNotFoundException e) {
                System.out.println("Error: File not found.");
            }
        }

    }
}