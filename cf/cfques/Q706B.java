import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Q706B {
    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        public FastReader() {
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
        FastReader sc = new FastReader();
        String nStr = sc.next();
        if (nStr == null) return;
        
        int n = Integer.parseInt(nStr);
        int[] x = new int[n];
        
        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
        }
        
        Arrays.sort(x);
        
        int q = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < q; i++) {
            int m = sc.nextInt();
            
            int low = 0;
            int high = n;
            
            while (low < high) {
                int mid = low + (high - low) / 2;
                if (x[mid] <= m) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }
            sb.append(low).append("\n");
        }
        
        System.out.print(sb.toString());
    }
}