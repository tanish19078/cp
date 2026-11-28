import java.io.*;
import java.util.*;

public class a {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int k = sc.ni();
            
            int otherParity = 1 - (k % 2);
            
            int countA = 0;
            for (int i = 0; i < n; i++) {
                if (sc.ni() % 2 == otherParity) {
                    countA++;
                }
            }
            
            int countB = 0;
            for (int i = 0; i < n; i++) {
                if (sc.ni() % 2 == otherParity) {
                    countB++;
                }
            }
            
            if (countA >= countB) {
                sb.append("YES\n");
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