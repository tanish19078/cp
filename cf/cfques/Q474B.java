import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Q474B {
    public static void main(String[] args) {
        FS sc = new FS();
        int n = sc.ni();
        if (n == -1) return;
        
        int[] p = new int[n];
        p[0] = sc.ni();
        for (int i = 1; i < n; i++) {
            p[i] = p[i - 1] + sc.ni();
        }
        
        int m = sc.ni();
        StringBuilder out = new StringBuilder();
        
        for (int i = 0; i < m; i++) {
            int q = sc.ni();
            int l = 0, r = n - 1;
            int ans = 0;
            
            while (l <= r) {
                int mid = (l + r) >>> 1;
                if (p[mid] >= q) {
                    ans = mid;
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }
            
            out.append(ans + 1).append("\n");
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
    }
}