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
            long max = -1;
            long min = Long.MAX_VALUE;
            
            for (int i = 0; i < n; i++) {
                long val = sc.nl();
                if (val > max) max = val;
                if (val < min) min = val;
            }
            
            if (max == min) {
                sb.append(max).append("\n");
            } else {
                long diff = max ^ min;
                int p = 63 - Long.numberOfLeadingZeros(diff);
                long ans = max | ((1L << p) - 1);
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
        
        int ni() throws IOException {
            return Integer.parseInt(nxt());
        }
        
        long nl() throws IOException {
            return Long.parseLong(nxt());
        }
    }
}