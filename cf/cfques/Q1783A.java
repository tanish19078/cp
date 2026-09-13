import java.io.InputStream;
import java.io.IOException;

public class Q1783A {
    static class FastScanner {
        InputStream in;
        byte[] buffer = new byte[1 << 16];
        int head = 0;
        int tail = 0;

        public FastScanner(InputStream in) {
            this.in = in;
        }

        public int nextInt() throws IOException {
            int c = read();
            while (c <= 32) {
                if (c == -1) return -1;
                c = read();
            }
            int res = 0;
            while (c > 32) {
                res = res * 10 + c - '0';
                c = read();
            }
            return res;
        }

        private int read() throws IOException {
            if (head >= tail) {
                head = 0;
                tail = in.read(buffer, 0, buffer.length);
                if (tail <= 0) return -1;
            }
            return buffer[head++];
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        int TestsNumT = fs.nextInt();
        if (TestsNumT == -1) return;

        StringBuilder out = new StringBuilder();

        for (int t = 0; t < TestsNumT; t++) {
            int n = fs.nextInt();
            int[] a = new int[n];
            
            for (int i = 0; i < n; i++) {
                a[i] = fs.nextInt();
            }

            if (a[0] == a[n - 1]) {
                out.append("NO\n");
            } else {
                out.append("YES\n");
                out.append(a[n - 1]).append(" ");
                for (int i = 0; i < n - 1; i++) {
                    out.append(a[i]).append(i == n - 2 ? "" : " ");
                }
                out.append("\n");
            }
        }

        System.out.print(out);
    }
}