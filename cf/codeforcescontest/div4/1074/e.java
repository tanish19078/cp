import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.Arrays;

public class e {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String ts = sc.nxt();
        if (ts == null) return;
        int t = Integer.parseInt(ts);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int m = sc.ni();
            int k = sc.ni();
            
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.ni();
            }
            
            int[] b = new int[m];
            for (int i = 0; i < m; i++) {
                b[i] = sc.ni();
            }
            Arrays.sort(b);
            
            String s = sc.nxt();
            
            int[] fx = new int[k + 2];
            int[] fy = new int[k + 2];
            Arrays.fill(fx, Integer.MAX_VALUE);
            Arrays.fill(fy, Integer.MAX_VALUE);
            
            int d = 0, ml = 0, mr = 0;
            for (int i = 0; i < k; i++) {
                if (s.charAt(i) == 'L') {
                    d--;
                    if (-d > ml) {
                        ml = -d;
                        if (ml <= k) fx[ml] = i + 1;
                    }
                } else {
                    d++;
                    if (d > mr) {
                        mr = d;
                        if (mr <= k) fy[mr] = i + 1;
                    }
                }
            }
            
            int[] dc = new int[k + 2];
            for (int i = 0; i < n; i++) {
                int p = Arrays.binarySearch(b, a[i]);
                int ins = -p - 1;
                int dl = Integer.MAX_VALUE;
                int dr = Integer.MAX_VALUE;
                
                if (ins > 0) {
                    dl = a[i] - b[ins - 1];
                }
                if (ins < m) {
                    dr = b[ins] - a[i];
                }
                
                int tl = Integer.MAX_VALUE;
                if (dl <= k) tl = fx[dl];
                
                int tr = Integer.MAX_VALUE;
                if (dr <= k) tr = fy[dr];
                
                int td = Math.min(tl, tr);
                if (td <= k) dc[td]++;
            }
            
            int al = n;
            for (int i = 1; i <= k; i++) {
                al -= dc[i];
                sb.append(al).append(i == k ? "" : " ");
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
    }
}