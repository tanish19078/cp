import java.io.*;
import java.util.*;

public class a {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String tsStr = br.readLine();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr.trim());
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            String s = br.readLine().trim();
            
            int c = 0;
            int first = -1;
            int last = -1;
            
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '1') {
                    c++;
                    if (first == -1) first = i;
                    last = i;
                }
            }
            
            if (c == 1) {
                sb.append(0).append("\n");
            } else if (c == 2) {
                sb.append(1).append("\n");
            } else {
                sb.append(last - first).append("\n");
            }
        }
        
        System.out.print(sb);
    }
}