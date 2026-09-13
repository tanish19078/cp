import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class d {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String ts = sc.nxt();
        if (ts == null) return;
        int t = Integer.parseInt(ts);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int m = sc.ni();
            long h = sc.nl();
            
            long[] a = new long[n];
            long[] cur = new long[n];
            int[] lu = new int[n];
            
            for (int i = 0; i < n; i++) {
                a[i] = sc.nl();
                cur[i] = a[i];
            }
            
            int grt = 0;
            
            for (int i = 1; i <= m; i++) {
                int b = sc.ni() - 1;
                long c = sc.nl();
                
                long val = (lu[b] < grt) ? a[b] : cur[b];
                val += c;
                
                if (val > h) {
                    grt = i;
                } else {
                    cur[b] = val;
                    lu[b] = i;
                }
            }
            
            for (int i = 0; i < n; i++) {
                long val = (lu[i] < grt) ? a[i] : cur[i];
                sb.append(val).append(i == n - 1 ? "" : " ");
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
                String l = br.readLine();
                if (l == null) return null;
                st = new StringTokenizer(l);
            }
            return st.nextToken();
        }
        
        int ni() throws IOException {
            return Integer.parseInt(nxt());
        }
        
        long nl() throws IOException {
            return Long.parseLong(nxt());
        }
    }
}