import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] pieces = {sc.nextInt(), sc.nextInt(), sc.nextInt()};
        
        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MIN_VALUE);
        dp[0] = 0;
        
        for (int i = 1; i <= n; i++) {
            for (int piece : pieces) {
                if (i >= piece) {
                    dp[i] = Math.max(dp[i], dp[i - piece] + 1);
                }
            }
        }
        
        System.out.println(dp[n]);
    }
}