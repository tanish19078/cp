import java.io.*;
import java.util.*;

public class Q4C {
    static class FS {
        BufferedReader r;
        StringTokenizer t;
        
        public FS() {
            r = new BufferedReader(new InputStreamReader(System.in));
        }
        
        String n() {
            while (t == null || !t.hasMoreElements()) {
                try {
                    t = new StringTokenizer(r.readLine());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return t.nextToken();
        }
        
        int ni() {
            return Integer.parseInt(n());
        }
    }

    public static void main(String[] a) {
        FS f = new FS();
        int n = f.ni();
        Map<String, Integer> m = new HashMap<>();
        StringBuilder b = new StringBuilder();
        
        while (n-- > 0) {
            String s = f.n();
            Integer c = m.get(s);
            if (c == null) {
                b.append("OK\n");
                m.put(s, 1);
            } else {
                b.append(s).append(c).append("\n");
                m.put(s, c + 1);
            }
        }
        System.out.print(b);
    }
}