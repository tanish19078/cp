package prelimsprep;

import java.util.*;

public class Q1364A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            int x = sc.nextInt();

            int[] a = new int[n];
            long total = 0;
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                total += a[i];
            }

            if (total % x != 0) {
                sb.append(n).append('\n');
                continue;
            }

            int ans = -1;

            long pref = 0;
            for (int i = 0; i < n; i++) {
                pref += a[i];
                if (pref % x != 0) {
                    ans = Math.max(ans, n - i - 1);
                    break;
                }
            }

            long suff = 0;
            for (int i = n - 1; i >= 0; i--) {
                suff += a[i];
                if (suff % x != 0) {
                    ans = Math.max(ans, i);
                    break;
                }
            }

            sb.append(ans).append('\n');
        }

        System.out.print(sb);
        sc.close();
    }
}