import java.io.*;
import java.util.*;

public class b {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String ts = sc.nxt();
        if (ts == null) return;
        int t = Integer.parseInt(ts);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int[] f = new int[101];
            
            for (int i = 0; i < n; i++) {
                f[sc.ni()]++;
            }
            
            for (int i = 1; i <= n; i++) {
                boolean found = false;
                for (int v = 100; v >= 1; v--) {
                    if (f[v] >= i) {
                        sb.append(v).append(" ");
                        found = true;
                    }
                }
                if (!found) break; 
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
    }
}