import java.io.*;
import java.util.*;

public class c {
    static class FastScanner {
        BufferedReader br;
        StringTokenizer st;

        public FastScanner() {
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

    static class Elem {
        int val;
        int type;
        
        Elem(int val, int type) {
            this.val = val;
            this.type = type;
        }
    }

    static long getMaxCost(List<Elem> elems, int ca, int cb) {
        int count_a = 0, count_b = 0, count_ab = 0;
        long sum = 0;
        for (Elem elem : elems) {
            int val = elem.val;
            int type = elem.type;
            if (type == 1) {
                if (count_a + 1 <= ca && count_a + 1 + count_b + count_ab <= ca + cb) {
                    count_a++;
                    sum += val;
                }
            } else if (type == 2) {
                if (count_b + 1 <= cb && count_a + count_b + 1 + count_ab <= ca + cb) {
                    count_b++;
                    sum += val;
                }
            } else {
                if (count_a + count_b + count_ab + 1 <= ca + cb) {
                    count_ab++;
                    sum += val;
                }
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        FastScanner sc = new FastScanner();
        PrintWriter out = new PrintWriter(System.out);

        String tStr = sc.next();
        if (tStr == null) {
            out.flush();
            return;
        }
        int TestsNumT = Integer.parseInt(tStr);

        while (TestsNumT-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int x = sc.nextInt();
            int y = sc.nextInt();

            int[] a = new int[x];
            for (int i = 0; i < x; i++) {
                a[i] = sc.nextInt();
            }

            int[] b = new int[y];
            for (int i = 0; i < y; i++) {
                b[i] = sc.nextInt();
            }

            List<Elem> elems = new ArrayList<>();
            int i = x - 1, j = y - 1;
            while (i >= 0 || j >= 0) {
                if (i >= 0 && j >= 0 && a[i] == b[j]) {
                    elems.add(new Elem(a[i], 3));
                    i--;
                    j--;
                } else if (j < 0 || (i >= 0 && a[i] > b[j])) {
                    elems.add(new Elem(a[i], 1));
                    i--;
                } else {
                    elems.add(new Elem(b[j], 2));
                    j--;
                }
            }

            long ans = 0;
            ans = Math.max(ans, getMaxCost(elems, Math.min(n - 1, x), Math.min(m, y)));
            ans = Math.max(ans, getMaxCost(elems, Math.min(n, x), Math.min(m - 1, y)));

            out.println(ans);
        }
        out.flush();
    }
}