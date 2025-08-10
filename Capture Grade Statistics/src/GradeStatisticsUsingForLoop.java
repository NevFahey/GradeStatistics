import java.util.Scanner;

public class GradeStatisticsUsingForLoop {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		// Initializing variables
		int numGrades = 10;
		double total = 0.0;
		double max = Double.NEGATIVE_INFINITY;
		double min = Double.POSITIVE_INFINITY;
		
		// for-loop for 10 grades
		for (int i = 1; i <= numGrades; i++) {
			System.out.print("Enter grade " + i + ": ");
			
			// Check if the input is a double
			if (scanner.hasNextDouble()) {
				double grade = scanner.nextDouble();
				
				// Checks if the grade entered is between 0 and 100
				if (grade < 0 || grade > 100) {
					System.out.println("Please Enter a grade between 0 and 100.");
					scanner.nextLine();
					i--; // Stops iteration from happening as grade was invalid
					continue; // Skips back to top of loop
				}
				
				// Add grade to the total
				total += grade;
				
				// Update the max and min when the grade entered is lower or higher than current max or min
				if (grade > max) {
					max = grade;
				}
				if (grade < min) {
					min = grade;
				}
				
				scanner.nextLine();
			} else {
				// If original input is not a number then prompt invalid message
				System.out.println("Invalid. Enter a number.");
				scanner.nextLine();
				i--; // Repeat the same grade
			}
		}
		
		// Calculate the average grade
		double average = total / numGrades;
		
		// Print the results
		System.out.println("\nResults:");
		System.out.println("Average: " + average);
		System.out.println("Maximum: " + max);
		System.out.println("Minimum: " + min);
		
		// Closing the scanner
		scanner.close();
	}

}
