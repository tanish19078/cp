import java.util.*;

public class DominoTiles {
    static final int MOD = 998244353;
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            System.out.println(solve(n, s));
        }
        
        sc.close();
    }
    
    public static int solve(int n, String s) {
        int ways = 0;
        
        for (int a = 0; a < 2; a++) {
            for (int b = 0; b < 2; b++) {
                if (isValidPattern(n, s, a, b)) {
                    ways++;
                }
            }
        }
        
        return ways;
    }
    
    public static boolean isValidPattern(int n, String s, int first, int second) {
        int[] pattern = new int[n];
        pattern[0] = first;
        pattern[1] = second;
        
        for (int i = 2; i < n; i++) {
            pattern[i] = 1 - pattern[i-2];
        }
        
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) != '?' && (s.charAt(i) - '0') != pattern[i]) {
                return false;
            }
        }
        
        return true;
    }
}