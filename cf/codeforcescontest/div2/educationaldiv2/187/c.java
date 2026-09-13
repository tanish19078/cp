import java.util.*;

public class c {

    static boolean check(long s, long m, long limit) {

        long f = 0;

        for (int i = 59; i >= 0; i--) {

            f <<= 1;

            if (((s >> i) & 1) == 1) {
                f++;
            }

            if (((m >> i) & 1) == 1) {
                f -= Math.min(limit, f);
            }
        }

        return f == 0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            long s = sc.nextLong();
            long m = sc.nextLong();

            if (!check(s, m, 1L << 60)) {
                System.out.println(-1);
                continue;
            }

            long low = 1;
            long high = 1L << 60;

            while (low <= high) {

                long mid = low + (high - low) / 2;

                if (check(s, m, mid)) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            System.out.println(low);
        }
    }
}