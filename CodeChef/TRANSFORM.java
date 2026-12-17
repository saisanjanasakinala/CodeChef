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
		
		while(t-- > 0) {
		    // Read the number of mushrooms eaten
		    int X = sc.nextInt();
		    
		    // Mario's states change in a cycle of 3:
		    // 0 -> NORMAL, 1 -> HUGE, 2 -> SMALL
		    int remainder = X % 3;
		    
		    if(remainder == 0) {
		        System.out.println("NORMAL");
		    }
		    else if(remainder == 1) {
		        System.out.println("HUGE");
		    }
		    else {
		        System.out.println("SMALL");
		    }
		}
		
		sc.close();
	}
}