import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Q514A {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String s = sc.nxt();
        if (s == null) return;
        
        char[] c = s.toCharArray();
        for (int i = 0; i < c.length; i++) {
            int d = c[i] - '0';
            if (d > 4) {
                if (i == 0 && d == 9) {
                    continue;
                }
                c[i] = (char) ('0' + 9 - d);
            }
        }
        
        System.out.println(new String(c));
    }
    
    static class FS {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");
        
        String nxt() throws IOException {
            while (!st.hasMoreTokens()) {
                String l = br.readLine();
                if (l == null) return null;
                st = new StringTokenizer(l);
            }
            return st.nextToken();
        }
    }
}