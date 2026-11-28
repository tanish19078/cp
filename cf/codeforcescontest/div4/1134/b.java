import java.io.*;
import java.util.*;

public class b {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            String s = sc.nxt();
            
            int switches = 0;
            char currentColor = 'R';
            
            for (int i = 0; i < n; i++) {
                if (currentColor != s.charAt(i)) {
                    switches++;
                    currentColor = s.charAt(i);
                }
                
                if (currentColor == 'R') {
                    currentColor = 'B';
                } else {
                    currentColor = 'R';
                }
            }
            
            sb.append(switches).append("\n");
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