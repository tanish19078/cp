import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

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
        String tStr = sc.next();
        if (tStr == null) return;
        
        int t = Integer.parseInt(tStr);
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int nonZeros = 0;
            int S = 0;

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                if (a[i] > 0) nonZeros++;
                S ^= a[i];
            }

            if (nonZeros <= 1) {
                out.append(0).append("\n");
            } else if (S == 0) {
                out.append(1).append("\n");
            } else {
                int ans = 0;
                for (int i = 0; i < n; i++) {
                    if ((S ^ a[i]) < a[i]) {
                        ans++;
                    }
                }
                out.append(ans % 998244353).append("\n");
            }
        }
        System.out.print(out);
    }
}