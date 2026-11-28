import java.io.*;
import java.util.*;

public class Q1857C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        String line = br.readLine();
        if (line == null) return;
        int t = Integer.parseInt(line.trim());

        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            while (st == null || !st.hasMoreTokens()) {
                line = br.readLine();
                if (line == null) break;
                st = new StringTokenizer(line);
            }
            int n = Integer.parseInt(st.nextToken());
            int m = n * (n - 1) / 2;

            int[] b = new int[m];
            for (int i = 0; i < m; i++) {
                while (st == null || !st.hasMoreTokens()) {
                    st = new StringTokenizer(br.readLine());
                }
                b[i] = Integer.parseInt(st.nextToken());
            }

            Arrays.sort(b);

            int idx = 0;
            for (int i = 1; i < n; i++) {
                sb.append(b[idx]).append(" ");
                idx += n - i;
            }
            sb.append(1000000000).append("\n");
        }

        System.out.print(sb);
    }
}