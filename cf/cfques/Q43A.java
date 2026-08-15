import java.util.*;

public class Q43A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());

        String team1 = null, team2 = null;
        int count1 = 0, count2 = 0;

        for (int i = 0; i < n; i++) {
            String team = sc.nextLine().trim();
            if (team1 == null || team.equals(team1)) {
                team1 = team;
                count1++;
            } else {
                team2 = team;
                count2++;
            }
        }

        System.out.println(count1 >= count2 ? team1 : team2);
    }
} 
