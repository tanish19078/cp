import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Q455A {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String ns = sc.nxt();
        if (ns == null) return;
        int n = Integer.parseInt(ns);
        
        long[] c = new long[100005];
        int m = 0;
        
        for (int i = 0; i < n; i++) {
            int v = sc.ni();
            c[v]++;
            if (v > m) m = v;
        }
        
        long[] dp = new long[m + 1];
        if (m >= 1) dp[1] = c[1];
        
        for (int i = 2; i <= m; i++) {
            long a = dp[i - 1];
            long b = dp[i - 2] + c[i] * i;
            dp[i] = Math.max(a, b);
        }
        
        System.out.println(m == 0 ? 0 : dp[m]);
    }
    
    static class FS {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");
        
        String nxt() throws IOException {
            while (!st.hasMoreTokens()) {
                String l = br.readLine();
                if (l == null) return null;
                st = new StringTokenizer(l);
            }
            return st.nextToken();
        }
        
        int ni() throws IOException {
            return Integer.parseInt(nxt());
        }
    }
}