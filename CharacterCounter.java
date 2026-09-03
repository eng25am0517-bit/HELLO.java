import java.util.HashMap;
import java.util.Map;

public class CharacterCounter {
    public static void main(String[] args) {
        String inputString = "hello world";
        
        // Call the method to count characters
        countCharacters(inputString);
    }

    public static void countCharacters(String str) {
        // Create a HashMap to store characters and their corresponding frequencies
        Map<Character, Integer> charCountMap = new HashMap<>();

        // Convert string to character array and iterate through it
        for (char c : str.toCharArray()) {
            // If the character is present, increment its count by 1
            // If it's not present, initialize its count to 0 and add 1
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
        }

        // Print the final character frequencies
        System.out.println("Character counts in \"" + str + "\":");
        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            System.out.println("'" + entry.getKey() + "' : " + entry.getValue());
        }
    }
}
