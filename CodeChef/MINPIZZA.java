import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        
        // Read the number of test cases
        int t = sc.nextInt();
        
        while (t-- > 0) {
            // Read N (number of friends) and X (slices per friend)
            int N = sc.nextInt();
            int X = sc.nextInt();
            
            // Total slices required
            int totalSlices = N * X;
            
            // Calculate the minimum pizzas needed (equivalent to ceiling of totalSlices / 4)
            int pizzas = (totalSlices + 3) / 4;
            
            // Print the result
            System.out.println(pizzas);
        }
    }
}