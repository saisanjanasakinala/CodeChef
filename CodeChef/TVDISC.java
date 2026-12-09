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
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();
            int d = scanner.nextInt();

            int price1 = a - c;
            int price2 = b - d;

            if (price1 < price2) {
                System.out.println("First");
            } else if (price1 > price2) {
                System.out.println("Second");
            } else {
                System.out.println("Any");
            }
        }
        scanner.close();
	}
}