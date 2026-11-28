import java.io.*;
import java.util.*;

public class a {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nl();
            }
            
            long p = 0;
            for (int i = n - 1; i >= 0; i--) {
                p = a[i] - p;
            }
            
            sb.append(p).append("\n");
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