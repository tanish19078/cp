import java.io.*;
import java.util.*;

public class c {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        StringBuilder sb = new StringBuilder();
        int t = fs.nextInt();

        while (t-- > 0) {
            int n = fs.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = fs.nextInt();
            }

            int m = n - 4;
            int[] v = new int[m];
            HashMap<Integer, Long> mp = new HashMap<>();
            long ans = 0;

            for (int i = 0; i < m; i++) {
                v[i] = a[i] + a[i + 2] - a[i + 4];
                long c = mp.getOrDefault(v[i], 0L);
                ans += c;
                mp.put(v[i], c + 1);
            }

            for (int i = 0; i < m; i++) {
                if (i + 2 < m && v[i] == v[i + 2]) ans--;
                if (i + 4 < m && v[i] == v[i + 4]) ans--;
            }

            sb.append(ans).append('\n');
        }

        System.out.print(sb);
    }

    static class FastScanner {
        private final InputStream in;
        private final byte[] b = new byte[1 << 16];
        private int ptr = 0, len = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(b);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return b[ptr++];
        }

        int nextInt() throws IOException {
            int c;
            do {
                c = read();
            } while (c <= ' ' && c != -1);

            int s = 1;
            if (c == '-') {
                s = -1;
                c = read();
            }

            int x = 0;
            while (c > ' ') {
                x = x * 10 + c - '0';
                c = read();
            }

            return x * s;
        }
    }
}
