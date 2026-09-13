import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Q1899C {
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
        String tStr = sc.next();
        if (tStr == null) return;
        
        int t = Integer.parseInt(tStr);
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            
            long maxSum = a[0];
            long currSum = a[0];
            
            for (int i = 1; i < n; i++) {
                if (Math.abs(a[i] % 2) != Math.abs(a[i - 1] % 2)) {
                    currSum = Math.max((long) a[i], currSum + a[i]);
                } else {
                    currSum = a[i];
                }
                if (currSum > maxSum) {
                    maxSum = currSum;
                }
            }
            
            sb.append(maxSum).append("\n");
        }
        
        System.out.print(sb);
    }
}