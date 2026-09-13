import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class a {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tStr = sc.nxt();
        if (tStr == null) return;
        int t = Integer.parseInt(tStr);
        
        StringBuilder out = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int k = sc.ni();
            String s = sc.nxt();
            
            int ans = 0;
            for (int i = 0; i < n; i += k) {
                boolean allNhoj = true;
                for (int j = 0; j < k; j++) {
                    if (s.charAt(i + j) == '0') {
                        allNhoj = false;
                        break;
                    }
                }
                if (allNhoj) {
                    ans++;
                }
            }
            
            out.append(ans).append("\n");
        }
        
        System.out.print(out);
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