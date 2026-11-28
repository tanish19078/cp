import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Q1294C {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String ts = sc.nxt();
        if (ts == null) return;
        int t = Integer.parseInt(ts);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int a = -1;
            int b = -1;
            int c = -1;
            
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    a = i;
                    break;
                }
            }
            
            if (a != -1) {
                int n2 = n / a;
                for (int i = a + 1; i * i < n2; i++) {
                    if (n2 % i == 0) {
                        b = i;
                        c = n2 / i;
                        break;
                    }
                }
            }
            
            if (a != -1 && b != -1 && c != -1 && c > b) {
                sb.append("YES\n").append(a).append(" ").append(b).append(" ").append(c).append("\n");
            } else {
                sb.append("NO\n");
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