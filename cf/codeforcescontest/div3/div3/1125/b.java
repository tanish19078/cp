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
            
            boolean[] printed = new boolean[n + 1];
            int[] stack = new int[n];
            int head = 0;
            
            for (int i = 1; i <= n; i++) {
                char c = s.charAt(i - 1);
                if (c == '1') {
                    stack[head++] = i;
                } else if (c == '2') {
                    if (head > 0) {
                        printed[stack[--head]] = true;
                    } else {
                        printed[i] = true;
                    }
                } else {
                    printed[i] = true;
                }
            }
            
            int count = 0;
            for (int i = 1; i <= n; i++) {
                if (!printed[i]) {
                    count++;
                }
            }
            
            sb.append(count).append("\n");
            for (int i = 1; i <= n; i++) {
                if (!printed[i]) {
                    sb.append(i).append(" ");
                }
            }
            sb.append("\n");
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