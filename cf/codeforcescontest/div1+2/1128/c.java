import java.io.*;
import java.util.*;

public class c {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int even = 0;
            int odd = 0;
            
            for (int i = 0; i < n; i++) {
                int a = sc.ni();
                if (a % 2 == 0) {
                    even++;
                } else {
                    odd++;
                }
            }
// wish that i had known things b4            
            if ((even == 1 && odd == 1) || (even == 0 && odd == 3)) {
                sb.append("Larpity\n");
            } else {
                sb.append("Moggity\n");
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