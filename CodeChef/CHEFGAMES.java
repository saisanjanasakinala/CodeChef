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
                int r1 = scanner.nextInt();
                int r2 = scanner.nextInt();
                int r3 = scanner.nextInt();
                int r4 = scanner.nextInt();
                
                // If the sum of all decisions is 0, all referees said 'IN'
                if (r1 + r2 + r3 + r4 == 0) {
                    System.out.println("IN");
                } else {
                    System.out.println("OUT");
                }
            }
        }
        
        scanner.close();
    }
}