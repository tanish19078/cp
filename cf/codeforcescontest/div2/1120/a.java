import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class a {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String ts = sc.nxt();
        if (ts == null) return;
        int t = Integer.parseInt(ts);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int c1 = 0;
            
            for (int i = 0; i < n; i++) {
                if (sc.ni() == 1) {
                    c1++;
                }
            }
            
            if (c1 >= (n + 1) / 2) {
                sb.append("Bessie\n");
            } else {
                sb.append("Elsie\n");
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