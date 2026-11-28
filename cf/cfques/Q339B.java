import java.io.*;
import java.util.*;

public class Q339B {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String nStr = sc.nxt();
        if (nStr == null) return;
        
        long n = Long.parseLong(nStr);
        int m = sc.ni();
        
        long c = 1;   
        long ans = 0; 
        
        for (int i = 0; i < m; i++) {
            long t = sc.nl(); 
            
            ans += (t - c + n) % n;
            c = t;
        }
        
        System.out.println(ans);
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