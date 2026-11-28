import java.io.*;
import java.util.*;

public class Q1857D {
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
            
            long[] b = new long[n];
            for (int i = 0; i < n; i++) {
                b[i] = sc.nl();
            }
            
            long maxC = Long.MIN_VALUE;
            long[] c = new long[n];
            for (int i = 0; i < n; i++) {
                c[i] = a[i] - b[i];
                if (c[i] > maxC) {
                    maxC = c[i];
                }
            }
            
            int count = 0;
            StringBuilder temp = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if (c[i] == maxC) {
                    count++;
                    temp.append(i + 1).append(" ");
                }
            }
            
            sb.append(count).append("\n");
            sb.append(temp.toString().trim()).append("\n");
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