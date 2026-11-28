import java.io.*;
import java.util.*;

public class a {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String ts = sc.nxt();
        if (ts == null) return;
        int t = Integer.parseInt(ts);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            char c = sc.nxt().charAt(0);
            String s = sc.nxt();
            
            int ans = 0;
            
            for (int i = 0; i < n / 2; i++) {
                char l = s.charAt(i);
                char r = s.charAt(n - 1 - i);
                
                if (l != r) {
                    if (l == c || r == c) {
                        ans++;
                    } else {
                        ans += 2;
                    }
                }
            }
            
            sb.append(ans).append("\n");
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