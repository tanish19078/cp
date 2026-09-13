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
            
            int oA = 0;
            for (int i = 0; i < n; i++) {
                a[i] = sc.ni();
                if (a[i] == 1) {
                    oA++;
                }
            }
            
            int zB = 0;
            int diff = 0;
            int oD = 0;
            
            for (int i = 0; i < n; i++) {
                int b = sc.ni();
                if (b == 0) {
                    zB++;
                }
                if (a[i] != b) {
                    diff++;
                    if (a[i] == 1) {
                        oD++;
                    }
                }
            }
            
            if (diff == 0) {
                sb.append(0).append("\n");
            } else if (oA == 0 || zB == 0) {
                sb.append(-1).append("\n");
            } else if (oD % 2 != 0) {
                sb.append(1).append("\n");
            } else {
                sb.append(2).append("\n");
            }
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