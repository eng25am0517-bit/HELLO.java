import java.util.HashMap;
import java.util.Map;

public class CharFrequency {
    public static Map<Character, Integer> getFrequency(String str) {
        Map<Character, Integer> freqMap = new HashMap<>();
        
        if (str == null || str.isEmpty()) {
            return freqMap;
        }

        // Traverse the string character by character
        for (char ch : str.toCharArray()) {
            // getOrDefault assigns 0 if the character is new, then adds 1
            freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
        }

        return freqMap;
    }

    public static void main(String[] args) {
        String input = "apple pie";
        Map<Character, Integer> result = getFrequency(input);
        
        // Print the frequencies
        for (Map.Entry<Character, Integer> entry : result.entrySet()) {
            System.out.println("'" + entry.getKey() + "' : " + entry.getValue());
        }
    }
}
