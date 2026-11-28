import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.PriorityQueue;
import java.util.Collections;

public class b {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String ts = sc.nxt();
        if (ts == null) return;
        int t = Integer.parseInt(ts);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int m = sc.ni();
            
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nl();
            }
            
            if (m == 1) {
                long max = Long.MIN_VALUE;
                for (int i = 0; i < n; i++) {
                    if (a[i] > max) max = a[i];
                }
                sb.append(max).append("\n");
                continue;
            }
            
            PriorityQueue<Long> pq = new PriorityQueue<>(Collections.reverseOrder());
            long sum = 0;
            
            for (int i = 0; i < m - 1; i++) {
                pq.add(a[i]);
                sum += a[i];
            }
            
            long ans = Long.MIN_VALUE;
            
            for (int i = m - 1; i < n; i++) {
                long cur = (long) m * a[i] - sum;
                if (cur > ans) {
                    ans = cur;
                }
                
                if (a[i] < pq.peek()) {
                    sum -= pq.poll();
                    pq.add(a[i]);
                    sum += a[i];
                }
            }
            
            sb.append(ans).append("\n");
        }
        
        System.out.print(sb);
    }
    
    static class FS {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");
        
        String nxt() throws IOException {
            while (!st.hasMoreTokens()) {
                String l = br.readLine();
                if (l == null) return null;
                st = new StringTokenizer(l);
            }
            return st.nextToken();
        }
        
        int ni() throws IOException {
            return Integer.parseInt(nxt());
        }
        
        long nl() throws IOException {
            return Long.parseLong(nxt());
        }
    }
}