import java.util.*;
import java.io.*;

public class Q1684B {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long a = Long.parseLong(st.nextToken());
            long b = Long.parseLong(st.nextToken());
            long c = Long.parseLong(st.nextToken());

            long y = b;
            long z = c;

            long delta = ((a - c) % b + b) % b;
            if (delta == 0) delta = b;

            long x = c + delta;

            sb.append(x).append(' ')
              .append(y).append(' ')
              .append(z).append('\n');
        }

        System.out.print(sb);
    }
}