
import java.util.Scanner;

class Main {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int[] freq = new int[26];

        // Count frequency
        for(int i = 0; i < s.length(); i++) {

            char ch = Character.toLowerCase(s.charAt(i));

            if(ch >= 'a' && ch <= 'z') {
                freq[ch - 'a']++;
            }
        }

        // Find maximum frequency
        int max = 0;
        int index = 0;

        for(int i = 0; i < 26; i++) {

            if(freq[i] > max) {
                max = freq[i];
                index = i;
            }
        }

        System.out.println((char)('a' + index));

        sc.close();
    }
}
