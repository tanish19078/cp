import java.io.*;
import java.util.*;

public class a1 {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int[] d = new int[n + 1];
            
            for (int k = 1; k <= n; k++) {
                int a = sc.ni();
                long l = (long) k * a;
                
                if (l < n) {
                    int r = (int) Math.min(n - 1, l + k - 1);
                    d[(int) l]++;
                    d[r + 1]--;
                }
            }
            
            int[] ans = new int[n];
            int sz = 0;
            int c = 0;
            
            for (int i = 0; i < n; i++) {
                c += d[i];
                if (c == 0) {
                    ans[sz++] = i;
                }
            }
            
            sb.append(sz).append("\n");
            for (int i = 0; i < sz; i++) {
                sb.append(ans[i]).append(i == sz - 1 ? "" : " ");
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