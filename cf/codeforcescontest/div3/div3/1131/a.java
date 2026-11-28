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
            int m = sc.ni();
            String p = sc.nxt();
            String q = sc.nxt();
            
            if (n != m + 3) {
                sb.append("NO\n");
                continue;
            }
            
            int[] countP = new int[26];
            int[] countQ = new int[26];
            
            for (int i = 0; i < n; i++) {
                countP[p.charAt(i) - 'a']++;
            }
            for (int i = 0; i < m; i++) {
                countQ[q.charAt(i) - 'a']++;
            }
            
            countP['s' - 'a']--;
            countP['i' - 'a']--;
            countP['x' - 'a']--;
            
            boolean possible = true;
            for (int i = 0; i < 26; i++) {
                if (countP[i] != countQ[i]) {
                    possible = false;
                    break;
                }
            }
            
            if (possible) {
                sb.append("YES\n");
            } else {
                sb.append("NO\n");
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
    }
}