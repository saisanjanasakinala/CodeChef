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
                
                // Calculate 10 percent discount
                int discount1 = x / 10;
                
                // Flat discount is 100
                int discount2 = 100;
                
                // Print the maximum of the two discounts
                System.out.println(Math.max(discount1, discount2));
            }
        }
        
        scanner.close();
    }
}