import java.io.*;
import java.util.*;

public class c2 {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            String a = sc.nxt();
            String b = sc.nxt();
            
            ArrayList<Integer> a_even = new ArrayList<>();
            ArrayList<Integer> a_odd = new ArrayList<>();
            ArrayList<Integer> b_even = new ArrayList<>();
            ArrayList<Integer> b_odd = new ArrayList<>();
            
            for (int i = 0; i < n; i++) {
                int ca = a.charAt(i) - '0';
                int cb = b.charAt(i) - '0';
                
                if (i % 2 == 1) {
                    ca = 1 - ca;
                    cb = 1 - cb;
                }
                
                if (ca == 1) {
                    if (i % 2 == 0) a_even.add(i);
                    else a_odd.add(i);
                }
                
                if (cb == 1) {
                    if (i % 2 == 0) b_even.add(i);
                    else b_odd.add(i);
                }
            }
            
            if (a_even.size() != b_even.size() || a_odd.size() != b_odd.size()) {
                sb.append("-1\n");
            } else {
                long ans = 0;
                for (int i = 0; i < a_even.size(); i++) {
                    ans += Math.abs(a_even.get(i) - b_even.get(i)) / 2;
                }
                for (int i = 0; i < a_odd.size(); i++) {
                    ans += Math.abs(a_odd.get(i) - b_odd.get(i)) / 2;
                }
                sb.append(ans).append("\n");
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