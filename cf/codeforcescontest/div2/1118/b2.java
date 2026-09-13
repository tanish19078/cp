import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class b2 {
    public static void main(String[] args) {
        FS sc = new FS();
        int t = sc.ni();
        if (t == -1) return;
        
        StringBuilder out = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int m = sc.ni();
            
            int[] cnt = new int[m + 1];
            for (int i = 0; i < n; i++) {
                cnt[sc.ni()]++;
            }
            
            int[] pref = new int[m + 1];
            for (int i = 1; i <= m; i++) {
                pref[i] = pref[i - 1] + cnt[i];
            }
            
            long[] baseS = new long[m + 2];
            for (int y = 1; y <= m; y++) {
                long sumVal = 0;
                for (int j = 1; j <= m / y; j++) {
                    int L = j * y;
                    int R = Math.min(m, (j + 1) * y - 1);
                    if (L <= R) {
                        sumVal += 1L * j * (pref[R] - pref[L - 1]);
                    }
                }
                baseS[y] = sumVal;
            }
            
            long[] maxBaseSuf = new long[m + 2];
            for (int y = m; y >= 1; y--) {
                maxBaseSuf[y] = Math.max(maxBaseSuf[y + 1], baseS[y]);
            }
            
            long[] ans = new long[m + 1];
            for (int k = 1; k <= m; k++) {
                if (k >= 20 || (1L << k) > m) {
                    ans[k] = maxBaseSuf[1];
                } else {
                    long K = 1L << k;
                    long ansK = 0;
                    
                    int limit = (int) (m / K + 1);
                    if (limit <= m) {
                        ansK = maxBaseSuf[limit];
                    }
                    
                    for (int y = 1; y <= m / K; y++) {
                        long sumVal = 0;
                        
                        for (int j = 1; j < K; j++) {
                            int L = j * y;
                            int R = Math.min(m, (j + 1) * y - 1);
                            if (L <= R) {
                                sumVal += 1L * j * (pref[R] - pref[L - 1]);
                            }
                        }
                        
                        int tailL = (int) (K * y);
                        if (tailL <= m) {
                            sumVal += (K - 1) * (pref[m] - pref[tailL - 1]);
                            sumVal += cnt[tailL];
                        }
                        
                        ansK = Math.max(ansK, sumVal);
                    }
                    ans[k] = ansK;
                }
            }
            
            for (int k = 1; k <= m; k++) {
                out.append(ans[k]).append(k == m ? "" : " ");
            }
            out.append("\n");
        }
        
        System.out.print(out);
    }
    
    static class FS {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");
        
        String next() {
            while (!st.hasMoreTokens()) {
                try {
                    String line = br.readLine();
                    if (line == null) return null;
                    st = new StringTokenizer(line);
                } catch (IOException e) {
                    return null;
                }
            }
            return st.nextToken();
        }
        
        int ni() {
            String res = next();
            if (res == null) return -1;
            return Integer.parseInt(res);
        }
    }
}