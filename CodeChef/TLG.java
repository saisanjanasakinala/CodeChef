import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        
        int cumulative1 = 0;
        int cumulative2 = 0;
        int maxLead = 0;
        int winner = 0;
        
        for (int i = 0; i < n; i++) {
            int score1 = sc.nextInt();
            int score2 = sc.nextInt();
            
            cumulative1 += score1;
            cumulative2 += score2;
            
            int currentLead;
            int currentLeader;
            
            if (cumulative1 > cumulative2) {
                currentLead = cumulative1 - cumulative2;
                currentLeader = 1;
            } else {
                currentLead = cumulative2 - cumulative1;
                currentLeader = 2;
            }
            
            if (currentLead > maxLead) {
                maxLead = currentLead;
                winner = currentLeader;
            }
        }
        
        System.out.println(winner + " " + maxLead);
        sc.close();
    }
}