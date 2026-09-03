import java.util.LinkedHashMap;
import java.util.Map;

public class FirstUniqueChar {
    public static char getFirstNonRepeated(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("String cannot be empty");
        }

        // LinkedHashMap keeps track of the original insertion order
        Map<Character, Integer> counts = new LinkedHashMap<>();

        // Build the frequency map
        for (char ch : str.toCharArray()) {
            counts.put(ch, counts.getOrDefault(ch, 0) + 1);
        }

        // The first character with a count of 1 is our target
        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        // Return a fallback null character if everything repeats
        return '\0'; 
    }

    public static void main(String[] args) {
        String input = "swiss";
        char result = getFirstNonRepeated(input);

        if (result != '\0') {
            System.out.println("First non-repeated character: " + result); // Output: w
        } else {
            System.out.println("All characters are repeated.");
        }
    }
}
