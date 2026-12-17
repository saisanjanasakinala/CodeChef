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
                int n = scanner.nextInt();
                int m = scanner.nextInt();
                
                // Chef needs n right shoes and max(0, n - m) left shoes
                int extraLeftShoes = Math.max(0, n - m);
                int totalShoesToBuy = n + extraLeftShoes;
                
                System.out.println(totalShoesToBuy);
            }
        }
        
        scanner.close();
    }
}