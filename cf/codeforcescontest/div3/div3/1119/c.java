import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class c {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String ts = sc.nxt();
        if (ts == null) return;
        int t = Integer.parseInt(ts);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int[] a = new int[n];
            int[] p = new int[n];
            
            int k = 0, f = -1, l = -1;
            
            for (int i = 0; i < n; i++) {
                a[i] = sc.ni();
                if (a[i] == 1) p[k++] = i;
                if (a[i] == -1) {
                    if (f == -1) f = i;
                    l = i;
                }
            }
            
            int bl = 0, bL = -1, bR = -1;
            
            if (k == 0) {
                if (f != -1) {
                    bL = f;
                    bR = l;
                }
            } else {
                for (int i = 0; i < k - 1; i++) {
                    int len = p[i + 1] - p[i] + 1;
                    if (len > bl) {
                        bl = len;
                        bL = p[i];
                        bR = p[i + 1];
                    }
                }
                
                if (f != -1 && f < p[0]) {
                    int len = p[0] - f + 1;
                    if (len > bl) {
                        bl = len;
                        bL = f;
                        bR = p[0];
                    }
                }
                
                if (l != -1 && l > p[k - 1]) {
                    int len = l - p[k - 1] + 1;
                    if (len > bl) {
                        bl = len;
                        bL = p[k - 1];
                        bR = l;
                    }
                }
            }
            
            if (bL != -1) a[bL] = 1;
            if (bR != -1) a[bR] = 1;
            
            for (int i = 0; i < n; i++) {
                if (a[i] == -1) a[i] = 0;
                sb.append(a[i]).append(i == n - 1 ? "" : " ");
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