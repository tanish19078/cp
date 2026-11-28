import java.io.*;
import java.util.*;

public class Q1915E {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            HashSet<Long> seen = new HashSet<>();
            seen.add(0L);
            
            long sum = 0;
            boolean found = false;
            
            for (int i = 0; i < n; i++) {
                long a = sc.nl();
                if (i % 2 == 0) {
                    sum += a;
                } else {
                    sum -= a;
                }
                
                if (!found && seen.contains(sum)) {
                    found = true;
                }
                seen.add(sum);
            }
            
            if (found) {
                sb.append("YES\n");
            } else {
                sb.append("NO\n");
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
        
        long nl() throws IOException {
            return Long.parseLong(nxt());
        }
    }
}