import java.io.*;
import java.util.*;

public class Q313B {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String s = sc.nxt();
        if (s == null) return;
        
        int n = s.length();
        int[] p = new int[n + 1];
        
        for (int i = 1; i < n; i++) {
            p[i] = p[i - 1];
            if (s.charAt(i - 1) == s.charAt(i)) {
                p[i]++;
            }
        }
        
        int m = sc.ni();
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < m; i++) {
            int l = sc.ni();
            int r = sc.ni();
            
            sb.append(p[r - 1] - p[l - 1]).append("\n");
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