import java.io.*;
import java.util.*;

public class b {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        Random rnd = new Random(); // For shuffling to prevent anti-quicksort TLE
        
        while (t-- > 0) {
            int n = sc.ni();
            long c = sc.nl();
            
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nl();
            }
            
            for (int i = n - 1; i > 0; i--) {
                int idx = rnd.nextInt(i + 1);
                long tmp = a[idx];
                a[idx] = a[i];
                a[i] = tmp;
            }
            Arrays.sort(a);
            
            int k = 0;
            for (int i = 0; i < n / 2; i++) {
                if (a[i] < c) {
                    k++;
                } else {
                    break;
                }
            }
            
            long ans = 0;
            for (int i = k; i < n; i++) {
                ans += (a[i] - c);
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
                String line = br.readLine();
                if (line == null) return null;
                st = new StringTokenizer(line);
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