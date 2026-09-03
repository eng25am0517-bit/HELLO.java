import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindDuplicates {
    public static List<Integer> findDuplicates(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>(); // Prevents duplicate entries in the result

        for (int num : arr) {
            // If the element is already in the 'seen' set, it's a duplicate
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }

        return new ArrayList<>(duplicates);
    }

    public static void main(String[] args) {
        int[] numbers = {4, 3, 2, 7, 8, 2, 3, 1, 3};
        List<Integer> result = findDuplicates(numbers);
        
        System.out.println("Duplicate elements: " + result); // Output: 
    }
}
