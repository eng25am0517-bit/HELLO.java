import java.util.Scanner; 
public class StudentResultAnalyzer { 
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter student's name: ");
            String name = scanner.nextLine();
            System.out.print("Enter marks for Subject 1 (out of 100): ");
            int subject1 = scanner.nextInt();
            System.out.print("Enter marks for Subject 2 (out of 100): ");
            int subject2 = scanner.nextInt();
            System.out.print("Enter marks for Subject 3 (out of 100): ");
            int subject3 = scanner.nextInt();
            int totalMarks = subject1 + subject2 + subject3;
            double average = (double) totalMarks / 3;
            boolean hasPassed = (subject1 >= 40 && subject2 >= 40 && subject3 >= 40);
            boolean hasDistinction = hasPassed && (average >= 75.0);
            boolean getsSpecialAward = hasPassed && (average >= 95.0);
            System.out.println("\n--- Final Result for " + name + " ---");
            System.out.println("Total Marks: " + totalMarks + " out of 300");
            System.out.println("Average: " + average + "%");
            if (hasPassed) {
                System.out.println("Result: PASSED");
                if (getsSpecialAward) {
                    System.out.println("Outstanding!");
                } else if (hasDistinction){
                    System.out.println("Excellent work!");
                }
            } else {
                System.out.println("Result: FAILED");
                System.out.println(" Try again you'll get it next time!");
            }
        }
    }
}