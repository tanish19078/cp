import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class b {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String ts = sc.nxt();
        if (ts == null) return;
        int t = Integer.parseInt(ts);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int k = sc.ni();
            
            if (k < n || k > 2 * n - 1) {
                sb.append("-1\n");
                continue;
            }
            
            int[][] a = new int[n][n];
            int x = 2 * n - k;
            int curr = 1;
            
            for (int i = 0; i < x - 1; i++) {
                a[i][i] = curr++;
            }
            
            int start = x - 1;
            a[start][start] = curr++;
            
            for (int i = start + 1; i < n; i++) {
                a[i][start] = curr++;
            }
            for (int j = start + 1; j < n; j++) {
                a[start][j] = curr++;
            }
            
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (a[i][j] == 0) {
                        a[i][j] = curr++;
                    }
                    sb.append(a[i][j]).append(j == n - 1 ? "" : " ");
                }
                sb.append("\n");
            }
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