import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Q1917B {
    public static void main(String[] args) {
        FastScanner sc = new FastScanner();
        int t = sc.nextInt();
        
        StringBuilder out = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            
            boolean[] seen = new boolean[26];
            long ans = 0; 
            
            for (int i = 0; i < n; i++) {
                int charIdx = s.charAt(i) - 'a';
                if (!seen[charIdx]) {
                    seen[charIdx] = true;
                    ans += (n - i);
                }
            }
            
            out.append(ans).append("\n");
        }
        
        System.out.print(out);
    }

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
}