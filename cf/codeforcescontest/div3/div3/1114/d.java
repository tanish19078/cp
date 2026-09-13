import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.Arrays;

public class d {
    public static void main(String[] args) {
        FS sc = new FS();
        int t = sc.ni();
        if (t == -1) return;
        
        StringBuilder out = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            long[] b = new long[n];
            for (int i = 0; i < n; i++) {
                b[i] = sc.nl();
            }
            
            long[] bs = b.clone();
            Arrays.sort(bs);
            
            if (bs[0] != 0) {
                out.append("-1\n");
                continue;
            }
            
            long[] v = new long[n];
            int[] c = new int[n];
            int k = 0;
            
            v[0] = bs[0];
            c[0] = 1;
            
            for (int i = 1; i < n; i++) {
                if (bs[i] == v[k]) {
                    c[k]++;
                } else {
                    k++;
                    v[k] = bs[i];
                    c[k] = 1;
                }
            }
            k++;
            
            long[] u = new long[k];
            boolean ok = true;
            
            for (int i = 0; i < k - 1; i++) {
                long d = v[i + 1] - v[i];
                
                if (d % c[i] != 0) {
                    ok = false;
                    break;
                }
                
                u[i] = d / c[i];
                
                if (i > 0 && u[i] <= u[i - 1]) {
                    ok = false;
                    break;
                }
            }
            
            if (!ok) {
                out.append("-1\n");
                continue;
            }
            
            if (k == 1) {
                u[0] = 1;
            } else {
                u[k - 1] = u[k - 2] + 1;
            }
            
            for (int i = 0; i < n; i++) {
                int l = 0, h = k - 1;
                int id = -1;
                
                while (l <= h) {
                    int m = (l + h) >>> 1;
                    if (v[m] == b[i]) {
                        id = m;
                        break;
                    } else if (v[m] < b[i]) {
                        l = m + 1;
                    } else {
                        h = m - 1;
                    }
                }
                
                out.append(u[id]).append(i == n - 1 ? "" : " ");
            }
            out.append("\n");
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
            while (st == null || !st.hasMoreTokens()) {
                try {
                    String line = br.readLine();
                    if (line == null) return null;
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