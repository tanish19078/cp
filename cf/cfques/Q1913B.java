import java.io.*;
import java.util.*;

public class Q1913B {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            String s = sc.nxt();
            int n = s.length();
            
            int c0 = 0;
            int c1 = 0;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '0') c0++;
                else c1++;
            }
            
            int ans = 0;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '0') {
                    if (c1 > 0) {
                        c1--;
                    } else {
                        ans = n - i;
                        break;
                    }
                } else {
                    if (c0 > 0) {
                        c0--;
                    } else {
                        ans = n - i;
                        break;
                    }
                }
            }
            
            sb.append(ans).append("\n");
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
    }
}