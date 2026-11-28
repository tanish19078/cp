import java.io.*;
import java.util.*;

public class c {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            long[] a = new long[n];
            
            long sum = 0;
            boolean allOnes = true;
            boolean middleGe2 = false;
            
            for (int i = 0; i < n; i++) {
                a[i] = sc.nl();
                sum += a[i];
                
                if (a[i] >= 2) {
                    allOnes = false;
                    if (i > 0 && i < n - 1) {
                        middleGe2 = true;
                    }
                }
            }
            
            if (allOnes) {
                sb.append("-1\n");
            } else if (middleGe2) {
                sb.append(sum - 1).append("\n");
            } else {
                sb.append(a[0] + a[n - 1] - 1).append("\n");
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