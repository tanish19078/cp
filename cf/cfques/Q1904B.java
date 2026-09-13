import java.util.*;

public class Q1904B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }
            
            Long[] sorted = new Long[n];
            for (int i = 0; i < n; i++) {
                sorted[i] = a[i];
            }
            Arrays.sort(sorted);
            
            long[] prefix = new long[n];
            prefix[0] = sorted[0];
            for (int i = 1; i < n; i++) {
                prefix[i] = prefix[i-1] + sorted[i];
            }
            
            int[] reachable = new int[n];
            int j = 0;
            for (int i = 0; i < n; i++) {
                if (j < i) j = i;
                while (j + 1 < n && prefix[j] >= sorted[j + 1]) {
                    j++;
                }
                reachable[i] = j;
            }
            
            Map<Long, Integer> map = new HashMap<>();
            for (int i = 0; i < n; i++) {
                map.put(sorted[i], i);
            }
            
            int[] ans = new int[n];
            for (int i = 0; i < n; i++) {
                int pos = map.get(a[i]);
                ans[i] = reachable[pos];
            }
            
            for (int i = 0; i < n; i++) {
                System.out.print(ans[i] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}