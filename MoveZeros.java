import java.util.Arrays;

public class MoveZeros {
    public static void moveZeroes(int[] nums) {
        if (nums == null || nums.length == 0) {
            return;
        }

        int insertPos = 0;

        // Step 1: If the current element is non-zero, 
        // move it forward to the 'insertPos' index
        for (int num : nums) {
            if (num != 0) {
                nums[insertPos++] = num;
            }
        }

        // Step 2: Fill the remaining indices with zeros
        while (insertPos < nums.length) {
            nums[insertPos++] = 0;
        }
    }

    public static void main(String[] args) {
        int[] numbers = {0, 1, 0, 3, 12};
        moveZeroes(numbers);
        
        System.out.println("Modified array: " + Arrays.toString(numbers)); 
        // Output: [1, 3, 12, 0, 0]
    }
}
