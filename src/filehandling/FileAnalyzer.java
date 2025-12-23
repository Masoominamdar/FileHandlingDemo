package filehandling;

import java.io.*;
import java.util.*;

public class FileAnalyzer {

    public static void main(String[] args) {

        String fileName = "sample.txt";

        // Task 2: Read file using FileReader (character by character)
        System.out.println("----- Reading using FileReader -----");
        readUsingFileReader(fileName);

        // Task 3: Read file using BufferedReader (line by line)
        System.out.println("\n----- Reading using BufferedReader -----");
        readUsingBufferedReader(fileName);

        // Task 4 & 5: File Analysis
        System.out.println("\n----- File Analysis -----");
        analyzeFile(fileName);
    }

    // Task 2
    public static void readUsingFileReader(String fileName) {
        try (FileReader fr = new FileReader(fileName)) {
            int ch;
            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }
        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }

    // Task 3
    public static void readUsingBufferedReader(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }

    // Task 4 & 5
    public static void analyzeFile(String fileName) {

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        String longestWord = "";
        String shortestWord = null;

        Set<String> uniqueWords = new HashSet<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = br.readLine()) != null) {
                lineCount++;
                charCount += line.length();

                String[] words = line.split("\\s+");
                wordCount += words.length;

                for (String word : words) {
                    word = word.replaceAll("[^a-zA-Z]", "").toLowerCase();
                    if (word.isEmpty()) continue;

                    uniqueWords.add(word);

                    if (word.length() > longestWord.length()) {
                        longestWord = word;
                    }

                    if (shortestWord == null || word.length() < shortestWord.length()) {
                        shortestWord = word;
                    }
                }
            }

            System.out.println("Lines: " + lineCount);
            System.out.println("Words: " + wordCount);
            System.out.println("Characters: " + charCount);
            System.out.println("Longest Word: " + longestWord);
            System.out.println("Shortest Word: " + shortestWord);
            System.out.println("Unique Words: " + uniqueWords.size());

        } catch (IOException e) {
            System.out.println("Error analyzing file");
        }
    }
}
