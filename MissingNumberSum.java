public class MissingNumberSum {
    public static int findMissing(int[] arr) {
        // The array has n-1 elements, so the maximum number 'n' is arr.length + 1
        int n = arr.length + 1;
        
        // Calculate expected sum of numbers from 1 to n
        // Note: Use long for sum to prevent integer overflow in large arrays
        long expectedSum = (long) n * (n + 1) / 2;
        
        // Calculate the actual sum of the array elements
        long actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }
        
        // The difference is the missing number
        return (int) (expectedSum - actualSum);
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 4, 5};
        System.out.println("Missing number: " + findMissing(numbers)); // Output: 3
    }
}
