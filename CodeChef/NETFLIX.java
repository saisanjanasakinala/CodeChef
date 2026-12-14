import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scanner = new Scanner(System.in);
		
		if (scanner.hasNextInt()) {
			int t = scanner.nextInt();
			
			while (t-- > 0) {
				int a = scanner.nextInt();
				int b = scanner.nextInt();
				int c = scanner.nextInt();
				int x = scanner.nextInt();
				
				// Check if any two can afford the subscription
				if ((a + b >= x) || (b + c >= x) || (a + c >= x)) {
					System.out.println("YES");
				} else {
					System.out.println("NO");
				}
			}
		}
		
		scanner.close();
	}
}