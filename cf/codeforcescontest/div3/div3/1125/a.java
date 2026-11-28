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
            int x0 = sc.ni();
            int y0 = sc.ni();
            int r = sc.ni();
            
            sb.append(x0 + r).append(" ").append(y0).append("\n");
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