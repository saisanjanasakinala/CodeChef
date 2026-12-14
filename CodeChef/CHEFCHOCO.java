import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scanner = new Scanner(System.in);
		
		// Read the number of test cases
		if (scanner.hasNextInt()) {
			int t = scanner.nextInt();
			
			while (t-- > 0) {
				int c = scanner.nextInt(); // Total chocolates needed
				int x = scanner.nextInt(); // Chocolates Chef currently has
				int y = scanner.nextInt(); // Cost of 1 chocolate
				
				// Calculate minimum money needed
				int chocolatesNeeded = c - x;
				int totalCost = chocolatesNeeded * y;
				
				// Print the result
				System.out.println(totalCost);
			}
		}
		
		scanner.close();
	}
}