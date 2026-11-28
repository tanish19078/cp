import java.io.*;
import java.util.*;

public class Q1487B {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            long n = sc.nl();
            long k = sc.nl();
            
            k--; 
            
            if (n % 2 == 0) {
                long ans = (k % n) + 1;
                sb.append(ans).append("\n");
            } else {
                long skips = k / (n / 2);
                long ans = ((k + skips) % n) + 1;
                sb.append(ans).append("\n");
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
        
        long nl() throws IOException {
            return Long.parseLong(nxt());
        }
    }
}