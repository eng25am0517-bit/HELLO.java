import java.util.Arrays;
import java.util.LinkedHashSet;

public class RemoveDuplicatesSet {
    public static void main(String[] args) {
        // Input array with duplicate elements
        int[] numbers = {5, 2, 8, 2, 5, 1, 9, 8};
        System.out.println("Original Array: " + Arrays.toString(numbers));

        // 1. Create a LinkedHashSet to filter out duplicates and maintain order
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        
        // 2. Add elements from the array to the set
        for (int num : numbers) {
            set.add(num);
        }

        // 3. Convert the Set back into a primitive int array
        int[] uniqueNumbers = new int[set.size()];
        int index = 0;
        for (int num : set) {
            uniqueNumbers[index++] = num;
        }

        // Output the result
        System.out.println("Array Without Duplicates: " + Arrays.toString(uniqueNumbers));
    }
}
