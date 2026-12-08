import java.util.*;

class CodeChef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int X = sc.nextInt();

            int cost = Math.max(X, 300) * 10;

            System.out.println(cost);
        }

        sc.close();
    }
}