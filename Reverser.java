import java.util.Scanner;

public class Reverser {
    public static int reverseNumber(int num) {
        int reversed = 0;
        
        while (num != 0) {
            int digit = num % 10;          
            reversed = reversed * 10 + digit;  
            num /= 10;                     
        }
        return reversed;
    }
    public static String reverseString(String str) {
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed = reversed + str.charAt(i);  
        }
        return reversed;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer to reverse: ");
        int inputNum = scanner.nextInt();
        int reversedNum = reverseNumber(inputNum);
        System.out.println("Reversed Number: " + reversedNum);
        scanner.nextLine(); 
        System.out.print("\nEnter a string to reverse: ");
        String inputStr = scanner.nextLine();
        String reversedStr = reverseString(inputStr);
        System.out.println("Reversed String: " + reversedStr);
        scanner.close();
    }
}
