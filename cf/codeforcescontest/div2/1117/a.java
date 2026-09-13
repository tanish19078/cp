import java.io.*;
import java.util.*;

public class a {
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

            boolean[] available = new boolean[26];

            for (int i = 0; i < n; i++) {
                String w = sc.next();
                available[w.charAt(0) - 'a'] = true;
            }

            boolean possible = true;

            for (int i = 0; i < m; i++) {
                String a = sc.next();
                for (int j = 0; j < a.length(); j++) {
                    if (!available[a.charAt(j) - 'A']) {
                        possible = false;
                    }
                }
            }

            if (possible) {
                out.println("YES");
            } else {
                out.println("NO");
            }
        }
        out.flush();
    }
}