import java.util.*;

public class Q1840C{
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            long q = sc.nextLong();
            
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }
            
            long ans = 0;
            long count = 0; 
            
            for (int i = 0; i < n; i++) {
                if (a[i] <= q) {
                    count++;
                } else {
                    if (count >= k) {
                        long len = count - k + 1;
                        ans += (len * (len + 1)) / 2;
                    }
                    count = 0;
                }
            }

            if (count >= k) {
                long len = count - k + 1;
                ans += (len * (len + 1)) / 2;
            }
            
            System.out.println(ans);
        }
        
        sc.close();
    }
}
