import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class c {
    public static void main(String[] args) {
        FS sc = new FS();
        int t = sc.ni();
        if (t == -1) return;
        
        StringBuilder out = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int m = sc.ni();
            
            long[] v = new long[n];
            for (int i = 0; i < n; i++) {
                v[i] = sc.nl();
            }
            
            long[][] a = new long[n][m];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    a[i][j] = sc.nl();
                }
            }
            
            int ans = m;
            long[] p = new long[2 * m];
            int ps = 0;
            
            for (int i = n - 1; i >= 0; i--) {
                for (int j = 0; j < m; j++) {
                    p[ps++] = a[i][j];
                }
                
                Arrays.sort(p, 0, ps);
                
                int kp = Math.min(ps, ans - 1);
                long[] np = new long[2 * m];
                
                for (int j = 0; j < kp; j++) {
                    np[j] = p[ps - 1 - j];
                }
                
                p = np;
                ps = kp;
                
                long sum = 0;
                for (int j = 0; j < ps; j++) {
                    sum += p[j];
                    if (sum >= v[i]) {
                        ans = Math.min(ans, j + 1);
                        ps = ans - 1;
                        break;
                    }
                }
            }
            
            out.append(ans).append("\n");
        }
        
        System.out.print(out);
    }
    
    static class FS {
        BufferedReader br;
        StringTokenizer st;
        
        public FS() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }
        
        String nxt() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    String line = br.readLine();
                    if (line == null) {
                        return null;
                    }
                    st = new StringTokenizer(line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }
        
        int ni() {
            String s = nxt();
            if (s == null) return -1;
            return Integer.parseInt(s);
        }
        
        long nl() {
            return Long.parseLong(nxt());
        }
    }
}