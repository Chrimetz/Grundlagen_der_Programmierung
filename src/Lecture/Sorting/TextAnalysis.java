package Lecture.Sorting;

import java.util.Locale;

public class TextAnalysis {
    public static void main(String[] args){
        TextAnalysis analysis = new TextAnalysis();
        String text = "Software Engineering ist wichtig " +
                " Software Engineering macht Systeme wartbar";

        text = text.toLowerCase();

        System.out.println("Words: " + analysis.countWords(text));
        System.out.println("Characters: " + analysis.countCharacters(text));
        System.out.println("Characters per word: " + analysis.countCharactersPerWord(text));
        System.out.println("Longest word length: " + analysis.longestWord(text));
        System.out.println("Shortest word length: " + analysis.shortestWord(text));
        String wordToCount = "software";
        System.out.println("Count of '" + wordToCount + "': " + analysis.countAmount(text, wordToCount));
        System.out.println("Number of different words: " + analysis.numberOfDifferentWords(text));
    }

    public int countWords(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        String[] words = text.trim().split("\\s+");
        return words.length;
    }

    public int countCharacters(String text) {
        if (text == null) {
            return 0;
        }
        return text.length();
    }

    public int countCharactersPerWord(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        String[] words = text.trim().split("\\s+");
        int totalCharacters = 0;
        for (String word : words) {
            totalCharacters += word.length();
        }
        return totalCharacters / words.length;
    }

    public int longestWord(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        String[] words = text.trim().split("\\s+");
        int maxLength = 0;
        String longestWord = "";
        for (String word : words) {
            if (word.length() > maxLength) {
                maxLength = word.length();
                longestWord = word;
            }
        }
        System.out.println("Longest word: " + longestWord);
        return maxLength;
    }

    public int shortestWord(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        String[] words = text.trim().split("\\s+");
        int minLength = Integer.MAX_VALUE;
        String shortestWord = "";
        for (String word : words) {
            if (word.length() < minLength) {
                minLength = word.length();
                shortestWord = word;
            }
        }
        System.out.println("Shortest word: " + shortestWord);
        return minLength;
    }

    public int countAmount(String text, String word) {
        if (text == null || text.isEmpty() || word == null || word.isEmpty()) {
            return 0;
        }
        String[] words = text.trim().split("\\s+");
        int count = 0;
        for (String w : words) {
            if (w.equals(word)) {
                count++;
            }
        }
        return count;
    }

    public int numberOfDifferentWords(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        String[] words = text.trim().split("\\s+");
        java.util.Set<String> uniqueWords = new java.util.HashSet<>();
        for (String word : words) {
            uniqueWords.add(word);
        }
        return uniqueWords.size();
    }
}
