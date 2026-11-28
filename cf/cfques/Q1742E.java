import java.io.*;
import java.util.*;

public class Q1742E {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int q = sc.ni();
            
            long[] pref = new long[n + 1];
            long[] maxA = new long[n + 1];
            
            for (int i = 1; i <= n; i++) {
                long a = sc.nl();
                pref[i] = pref[i - 1] + a;
                maxA[i] = Math.max(maxA[i - 1], a);
            }
            
            for (int i = 0; i < q; i++) {
                long k = sc.nl();
                int low = 1, high = n, ans = 0;
                
                while (low <= high) {
                    int mid = low + (high - low) / 2;
                    if (maxA[mid] <= k) {
                        ans = mid;
                        low = mid + 1;
                    } else {
                        high = mid - 1;
                    }
                }
                
                sb.append(pref[ans]).append(" ");
            }
            sb.append("\n");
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