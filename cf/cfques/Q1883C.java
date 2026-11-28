import java.io.*;
import java.util.*;

public class Q1883C {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String ts = sc.nxt();
        if (ts == null) return;
        int t = Integer.parseInt(ts);
        
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = sc.ni();
            int k = sc.ni();
            
            int mn = k;
            int e = 0;
            
            for (int i = 0; i < n; i++) {
                int a = sc.ni();
                if (a % 2 == 0) e++;
                
                int r = a % k;
                int req = r == 0 ? 0 : k - r;
                mn = Math.min(mn, req);
            }
            
            if (k == 4) {
                mn = Math.min(mn, Math.max(0, 2 - e));
            }
            
            sb.append(mn).append("\n");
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