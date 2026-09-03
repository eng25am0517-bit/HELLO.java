public class WordReverser {
    public static String reverseWords(String sentence) {
        if (sentence == null || sentence.isEmpty()) {
            return sentence;
        }

        // Split the sentence by one or more whitespace characters
        String[] words = sentence.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            // Reverse the current word using StringBuilder
            StringBuilder reversedWord = new StringBuilder(words[i]);
            result.append(reversedWord.reverse());

            // Add space between words, but not after the last word
            if (i < words.length - 1) {
                result.append(" ");
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String input = "Java is easy";
        String output = reverseWords(input);
        
        System.out.println("Original: " + input);
        System.out.println("Reversed: " + output); // Output: avaJ si ysae
    }
}
