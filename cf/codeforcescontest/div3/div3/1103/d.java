import java.io.InputStream;
import java.io.IOException;

public class d {
    
    static class FastScanner {
        private InputStream stream;
        private byte[] buf = new byte[1 << 16];
        private int head, tail;

        public FastScanner(InputStream stream) {
            this.stream = stream;
        }

        private int read() {
            if (head >= tail) {
                head = 0;
                try {
                    tail = stream.read(buf, 0, buf.length);
                } catch (IOException e) {
                    return -1;
                }
                if (tail <= 0) return -1;
            }
            return buf[head++];
        }

        public int nextInt() {
            int c = read();
            while (c <= 32) {
                if (c == -1) return -1;
                c = read();
            }
            int res = 0;
            while (c > 32) {
                res = res * 10 + (c - '0');
                c = read();
            }
            return res;
        }
    }

    public static void main(String[] args) {
        FastScanner sc = new FastScanner(System.in);
        int t = sc.nextInt();
        if (t == -1) return;
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            
            int[] count = new int[n + 1];
            for (int i = 0; i < n; i++) {
                count[sc.nextInt()]++;
            }
            
            int min_V_false = Integer.MAX_VALUE;
            boolean possible = false;
            
            for (int v = n; v >= 1; v--) {
                if (count[v] > 0) {
                    boolean w = (min_V_false != Integer.MAX_VALUE && min_V_false <= v + k);
                    boolean f = (count[v] % 2 == 0) || w;
                    
                    if (f) {
                        possible = true;
                        break;
                    } else {
                        if (v < min_V_false) {
                            min_V_false = v;
                        }
                    }
                }
            }
            
            if (possible) {
                sb.append("YES\n");
            } else {
                sb.append("NO\n");
            }
        }
        
        System.out.print(sb.toString());
    }
}
