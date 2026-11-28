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
            int k = sc.ni();
            
            int[] count = new int[n + 2];
            for (int i = 0; i < n; i++) {
                int a = sc.ni();
                if (a <= n) {
                    count[a]++;
                }
            }
            
            int ans = 0;
            int pref = 0;
            
            for (int v = 0; v <= n + 1; v++) {
                if (count[v] == 0) {
                    ans = v;
                    break;
                }
                
                pref += count[v];
                if (pref < (v + 1) * k) {
                    ans = v;
                    break;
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