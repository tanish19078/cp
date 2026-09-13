import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class b1 {
    
    static class FastScanner {
        BufferedReader br;
        StringTokenizer st;

        public FastScanner() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    st = new StringTokenizer(br.readLine());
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
        
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            
            int[] c = new int[m + 2];
            for (int i = 0; i < n; i++) {
                c[sc.nextInt()]++;
            }
            
            int[] s = new int[m + 2];
            for (int i = m; i >= 1; i--) {
                s[i] = s[i + 1] + c[i];
            }
            
            int ans = 0;
            for (int i = 1; i <= m; i++) {
                int cur = s[i];
                if (2 * i <= m) {
                    cur += c[2 * i];
                }
                if (cur > ans) {
                    ans = cur;
                }
            }
            System.out.println(ans);
        }
    }
}