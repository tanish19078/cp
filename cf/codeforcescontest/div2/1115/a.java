import java.util.*;

public class a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            
            long sum = 0;
            HashMap<Integer, Integer> freq = new HashMap<>();
            
            int max_f = 0;
            long max_f_val = 0;
            
            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                sum += x;
                
                int crtfreq = freq.getOrDefault(x, 0) + 1;
                freq.put(x, crtfreq);
                
                if (crtfreq > max_f) {
                    max_f = crtfreq;
                    max_f_val = x;
                }
            }
            
            int S = n - max_f;

            long over = Math.max(0, max_f - S - 2);
            
            long ans = sum - over * max_f_val;
            
            System.out.println(ans);
        }
        
        sc.close();
    }
} 