public class LongestWordFinder {
    public static String findLongestWord(String sentence) {
        if (sentence == null || sentence.trim().isEmpty()) {
            return "";
        }

        // Split the sentence by one or more spaces
        // Includes regex to strip punctuation like commas or periods from words
        String[] words = sentence.split("[\\s.,!?]+");
        String longestWord = "";

        for (String word : words) {
            // Update longestWord if the current word is strictly longer
            if (word.length() > longestWord.length()) {
                longestWord = word;
            }
        }

        return longestWord;
    }

    public static void main(String[] args) {
        String input = "Java programming is interesting";
        String result = findLongestWord(input);
        
        System.out.println("Longest word: " + result); // Output: programming
    }
}
