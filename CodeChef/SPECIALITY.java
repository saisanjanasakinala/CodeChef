import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            int z = scanner.nextInt();

            // Check if X is the maximum
            if (x > Math.max(y, z)) {
                System.out.println("Setter");
            } 
            // Check if Y is the maximum
            else if (y > Math.max(x, z)) {
                System.out.println("Tester");
            } 
            // Otherwise, Z must be the maximum
            else {
                System.out.println("Editorialist");
            }
        }
        scanner.close();
	}
}