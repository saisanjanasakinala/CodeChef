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
				int x = scanner.nextInt();
				int y = scanner.nextInt();
				int z = scanner.nextInt();
				
				// Check conditions based on budget
				if (x + y <= z) {
					System.out.println(2);
				} else if (x <= z) {
					System.out.println(1);
				} else {
					System.out.println(0);
				}
			}
		}
		
		scanner.close();
	}
}