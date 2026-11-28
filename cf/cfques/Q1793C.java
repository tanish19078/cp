import java.io.*;
import java.util.*;

public class Q1793C {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String ts = sc.next();
        if (ts == null) return;
        int t = Integer.parseInt(ts);

        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                a[i] = sc.nextInt();
            }

            int l = 1;
            int r = n;
            int minVal = 1;
            int maxVal = n;

            while (l <= r) {
                if (a[l] == minVal) {
                    l++;
                    minVal++;
                } else if (a[l] == maxVal) {
                    l++;
                    maxVal--;
                } else if (a[r] == minVal) {
                    r--;
                    minVal++;
                } else if (a[r] == maxVal) {
                    r--;
                    maxVal--;
                } else {
                    break;
                }
            }

            if (l <= r) {
                sb.append(l).append(" ").append(r).append("\n");
            } else {
                sb.append(-1).append("\n");
            }
        }

        System.out.print(sb);
    }

    static class FS {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        String next() throws IOException {
            while (!st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) return null;
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }
}