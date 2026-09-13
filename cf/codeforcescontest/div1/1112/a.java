import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class a {
    public static void main(String[] args) {
        FS sc = new FS();
        int t = sc.ni();
        if (t == -1) return;
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int[] l = new int[n + 1];
            int[] r = new int[n + 1];
            int[] u = new int[n + 1];
            int[] v = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                l[i] = sc.ni();
                r[i] = sc.ni();
                u[i] = sc.ni();
                v[i] = sc.ni();
            }
            
            int a = 0;
            for (int m = n; m >= 1; m--) {
                int lst = 0;
                boolean ok = true;
                
                for (int x = 1; x <= m; x++) {
                    boolean fd = false;
                    int rr = m - x + 1;
                    int lm = n - m + x;
                    
                    for (int i = lst + 1; i <= lm; i++) {
                        if ((x < l[i] || x > r[i]) && (rr < u[i] || rr > v[i])) {
                            lst = i;
                            fd = true;
                            break;
                        }
                    }
                    
                    if (!fd) {
                        ok = false;
                        break;
                    }
                }
                
                if (ok) {
                    a = m;
                    break;
                }
            }
            sb.append(a).append("\n");
        }
        System.out.print(sb);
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
    }
}