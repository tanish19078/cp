import java.io.*;
import java.util.*;

public class b {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int q = sc.ni();
            
            int[] a = new int[n + 1];
            int evenCount = 0;
            
            for (int i = 1; i <= n; i++) {
                a[i] = sc.ni();
                if (Integer.bitCount(a[i]) % 2 == 0) {
                    evenCount++;
                }
            }
            
            // Output initial state
            sb.append(evenCount).append("\n");
            
            // Process updates
            for (int i = 0; i < q; i++) {
                int p = sc.ni();
                int x = sc.ni();
                
                // If the old value had an even popcount, decrement
                if (Integer.bitCount(a[p]) % 2 == 0) {
                    evenCount--;
                }
                
                a[p] = x;
                
                // If the new value has an even popcount, increment
                if (Integer.bitCount(a[p]) % 2 == 0) {
                    evenCount++;
                }
                
                // Output state after update
                sb.append(evenCount).append("\n");
            }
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
    }
}