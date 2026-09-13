import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class d {
    public static void main(String[] args) {
        FS sc = new FS();
        int t = sc.ni();
        if (t == -1) return;
        
        StringBuilder out = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            long[] a = new long[n];
            
            for (int i = 0; i < n; i++) {
                a[i] = sc.nl();
            }
            
            long p = 0;
            boolean ok = true;
            
            for (int i = 0; i < n; i++) {
                long b = sc.nl();
                p += (b - a[i]);
                if (p < 0) {
                    ok = false;
                }
            }
            
            out.append(ok ? "YES\n" : "NO\n");
        }
        
        System.out.print(out);
    }
    
    static class FS {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");
        
        String nxt() {
            while (!st.hasMoreTokens()) {
                try {
                    String line = br.readLine();
                    if (line == null) return null;
                    st = new StringTokenizer(line);
                } catch (IOException e) {
                    return null;
                }
            }
            return st.nextToken();
        }
        
        int ni() {
            String res = nxt();
            if (res == null) return -1;
            return Integer.parseInt(res);
        }
        
        long nl() {
            String res = nxt();
            if (res == null) return -1;
            return Long.parseLong(res);
        }
    }
}