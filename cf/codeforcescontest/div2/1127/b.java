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
            long max_s = sc.nl();
            long min_s = max_s;
            long ans = max_s;
            
            for (int i = 1; i < n; i++) {
                long a = sc.nl();
                
                long maxAbsS = Math.max(Math.abs(max_s), Math.abs(min_s));
                long currentMaxA = a + maxAbsS;
                if (currentMaxA > ans) {
                    ans = currentMaxA;
                }
                
                long next_max_s = Math.max(a, a + 2 * max_s);
                long next_min_s = Math.min(a, a + 2 * min_s);
                
                max_s = next_max_s;
                min_s = next_min_s;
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