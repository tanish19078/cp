import java.io.*;
import java.util.*;

public class b {
    static class FastScanner {
        BufferedReader br;
        StringTokenizer st;

        public FastScanner() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    String line = br.readLine();
                    if (line == null) return null;
                    st = new StringTokenizer(line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }
        
        long nextLong() {
            return Long.parseLong(next());
        }
    }

    public static void main(String[] args) {
        FastScanner sc = new FastScanner();
        PrintWriter out = new PrintWriter(System.out);

        String tStr = sc.next();
        if (tStr == null) return;
        int t = Integer.parseInt(tStr);

        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();

            long a1 = 0;
            for (int i = 0; i < n; i++) {
                long a = sc.nextLong();
                if (i == 0) a1 = a;
            }

            long b1 = 0;
            for (int i = 0; i < m; i++) {
                long b = sc.nextLong();
                if (i == 0) b1 = b;
            }

            long hitsVerNeeds = a1 + n - 1;
            long hitsBeaNeeds = b1 + m - 1;

            if (hitsBeaNeeds <= hitsVerNeeds) {
                out.println(1);
            } else {
                out.println(2);
            }
        }
        out.flush();
    }
}