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
            
            if (n <= 3) {
                sb.append("-1\n");
                continue;
            }
            
            int[] p = new int[n + 1];
            int start;
            
            if (n % 2 == 0) {
                p[1] = 4; 
                p[2] = 3; 
                p[3] = 2; 
                p[4] = 1;
                start = 5;
            } else {
                p[1] = 4; 
                p[2] = 5; 
                p[3] = 2; 
                p[4] = 1; 
                p[5] = 3;
                start = 6;
            }
            
            for (int i = start; i <= n; i += 2) {
                p[i] = i + 1;
                p[i + 1] = i;
            }
            
            for (int i = 1; i <= n; i++) {
                sb.append(p[i]).append(i == n ? "" : " ");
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