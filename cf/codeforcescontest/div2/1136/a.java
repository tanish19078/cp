import java.io.*;
import java.util.*;

public class a {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);

        int[] maxDmg = new int[305];
        for (int m = 1; m <= 300; m++) {
            int best = 0;
            for (int c = 0; c <= m; c++) {
                int a = m - c;
                int dmg;
                if (c <= a) {
                    dmg = a + c * (c + 1) / 2;
                } else {
                    dmg = a * (c + 1) - a * (a - 1) / 2;
                }
                if (dmg > best) {
                    best = dmg;
                }
            }
            maxDmg[m] = best;
        }

        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int x = sc.ni();
            int ans = 1;
            while (maxDmg[ans] < x) {
                ans++;
            }
            sb.append(ans).append("\n");
        }

        System.out.print(sb);
    }

    static class FS {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        String nxt() throws IOException {
            while (!st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) return null;
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        }

        int ni() throws IOException {
            return Integer.parseInt(nxt());
        }
    }
}