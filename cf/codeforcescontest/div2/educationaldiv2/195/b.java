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
            String s = sc.nxt();
            int n = s.length();
            
            boolean hasSame = false;
            boolean hasAlt = false;
            
            for (int i = 1; i < n - 1; i++) {
                char prev = s.charAt(i - 1);
                char curr = s.charAt(i);
                char next = s.charAt(i + 1);
                
                if (prev == curr && curr == next) {
                    hasSame = true;
                }
                if (prev != curr && curr != next) {
                    hasAlt = true;
                }
                
                if (hasSame && hasAlt) break;
            }
            
            int ans = 1 + (hasSame ? 1 : 0) + (hasAlt ? 1 : 0);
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
    }
}