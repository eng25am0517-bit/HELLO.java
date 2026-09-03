import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

public class DuplicateRemover {
    public static int[] removeDuplicates(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }

        // LinkedHashSet guarantees unique elements + original insertion order
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for (int num : arr) {
            set.add(num);
        }

        // Convert the Set back into a primitive int array
        int[] result = new int[set.size()];
        int index = 0;
        for (int num : set) {
            result[index++] = num;
        }

        return result;
    }

    public static void main(String[] args) {
        int[] numbers = {4, 5, 4, 3, 2, 5, 1};
        int[] uniqueNumbers = removeDuplicates(numbers);
        
        // Output: [4, 5, 3, 2, 1]
        System.out.println(Arrays.toString(uniqueNumbers)); 
    }
}
