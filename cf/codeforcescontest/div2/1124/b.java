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
            HashMap<Integer,Integer> f = new HashMap<>();
                    
            for (int i = 0; i < n; i++) {
                int v = sc.ni();
                
      
                for (int stx = 0; stx < 120; stx++) {
                    int next = 0;
                    int temp = v;
                    while (temp > 0) {
                        int d = temp % 10;
                        next += d * d;
                        temp /= 10;
                    }
                    v = next;
                }
                
                f.put(v, f.getOrDefault(v, 0) + 1);
            }
            
            long ans = 0;
            for (int count : f.values()) {
                ans += (long) count * (count - 1) / 2;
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
        
        int ni() throws IOException {
            return Integer.parseInt(nxt());
        }
    }
}