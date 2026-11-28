import java.io.*;
import java.util.*;

public class d {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            String s = sc.nxt();
            
            boolean[] edge = new boolean[26];
            
            for (int i = 0; i < n / 2; i++) {
                char u = s.charAt(i);
                char v = s.charAt(n - 1 - i);
                
                if (u != v) {
                    int maxChar = Math.max(u, v) - 'a';
                    int minChar = Math.min(u, v) - 'a';
                    
                    for (int c = maxChar; c > minChar; c--) {
                        edge[c] = true;
                    }
                }
            }
            
            int count = 0;
            for (int i = 0; i < 26; i++) {
                if (edge[i]) count++;
            }
            sb.append(count).append("\n");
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