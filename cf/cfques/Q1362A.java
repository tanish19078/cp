import java.io.*;
import java.util.*;

public class Q1362A {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            long a = sc.nl();
            long b = sc.nl();
            
            if (a == b) {
                sb.append(0).append("\n");
                continue;
            }
            
            long ratio = 0;
            if (a < b) {
                if (b % a != 0) {
                    sb.append(-1).append("\n");
                    continue;
                }
                ratio = b / a;
            } else {
                if (a % b != 0) {
                    sb.append(-1).append("\n");
                    continue;
                }
                ratio = a / b;
            }
            
            long k = 0;
            while (ratio % 2 == 0) {
                ratio /= 2;
                k++;
            }
            
            if (ratio != 1) {
                sb.append(-1).append("\n");
            } else {
                sb.append((k + 2) / 3).append("\n");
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
        
        long nl() throws IOException {
            return Long.parseLong(nxt());
        }
    }
}