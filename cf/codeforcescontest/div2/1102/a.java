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
            long[] b = new long[n];
            for (int i = 0; i < n; i++) {
                b[i] = sc.nl();
            }
            
            Arrays.sort(b);
            
            for (int i = 0; i < n / 2; i++) {
                long temp = b[i];
                b[i] = b[n - 1 - i];
                b[n - 1 - i] = temp;
            }
            
            boolean isValid = true;
            for (int i = 2; i < n; i++) {
                if (b[i] != b[i - 2] % b[i - 1]) {
                    isValid = false;
                    break;
                }
            }
            
            if (isValid) {
                sb.append(b[0]).append(" ").append(b[1]).append("\n");
            } else {
                sb.append("-1\n");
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
        
        long nl() throws IOException {
            return Long.parseLong(nxt());
        }
    }
}