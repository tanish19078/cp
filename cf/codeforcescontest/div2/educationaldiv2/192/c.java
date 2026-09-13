import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.Arrays;

public class c {
    public static void main(String[] args) {
        FS sc = new FS();
        int t = sc.ni();
        if (t == -1) return;
        
        StringBuilder out = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            long k = sc.nl();
            
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.ni();
            }
            
            int[] s = new int[n];
            int m = 0;
            int current = a[0];
            int count = 1;
            
            for (int i = 1; i < n; i++) {
                if (a[i] == current) {
                    count++;
                } else {
                    s[m++] = count;
                    current = a[i];
                    count = 1;
                }
            }
            s[m++] = count;
            
            Arrays.sort(s, 0, m);
            
            long S = 0;
            int ans = 0;
            
            for (int c = 1; c <= m; c++) {
                S += s[m - c];
                
                boolean ok = (c == m) || (s[m - c - 1] < s[m - c]);
                
                if (ok) {
                    long rem = k - S;
                    if (rem % c == 0) {
                        long X = rem / c;
                        if (X >= 1 - s[m - c]) {
                            ans++;
                        }
                    }
                }
            }
            
            out.append(ans).append("\n");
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
                } catch (Exception e) {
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