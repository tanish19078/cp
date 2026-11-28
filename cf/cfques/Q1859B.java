import java.io.*;
import java.util.*;

public class Q1859B {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String ts = sc.nxt();
        if (ts == null) return;
        int t = Integer.parseInt(ts);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            
            long g1 = Long.MAX_VALUE;
            long g2 = Long.MAX_VALUE;
            long s = 0;
            
            for (int i = 0; i < n; i++) {
                int m = sc.ni();
                long m1 = Long.MAX_VALUE;
                long m2 = Long.MAX_VALUE;
                
                for (int j = 0; j < m; j++) {
                    long v = sc.nl();
                    if (v < m1) {
                        m2 = m1;
                        m1 = v;
                    } else if (v < m2) {
                        m2 = v;
                    }
                }
                
                if (m1 < g1) g1 = m1;
                if (m2 < g2) g2 = m2;
                
                s += m2;
            }
            
            sb.append(s - g2 + g1).append("\n");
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