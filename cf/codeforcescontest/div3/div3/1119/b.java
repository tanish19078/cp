import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.HashMap;

public class b {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String ts = sc.nxt();
        if (ts == null) return;
        int t = Integer.parseInt(ts);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            
            int o = 0;
            int m0 = 0;
            int m2 = 0;
            int mf = 0;
            
            HashMap<Integer, Integer> hm = new HashMap<>();
            
            for (int i = 0; i < n; i++) {
                int v = sc.ni();
                
                if (v % 2 != 0) {
                    o++;
                } else if (v % 4 == 0) {
                    m0++;
                } else {
                    m2++;
                }
                
                int c = hm.getOrDefault(v, 0) + 1;
                hm.put(v, c);
                if (c > mf) {
                    mf = c;
                }
            }
            
            int a = Math.max(mf, o);
            a = Math.max(a, m0);
            a = Math.max(a, m2);
            
            sb.append(a).append("\n");
        }
        
        System.out.print(sb);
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