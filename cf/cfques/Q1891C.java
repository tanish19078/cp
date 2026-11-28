import java.io.*;
import java.util.*;

public class Q1891C {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nl();
            }
            
            Arrays.sort(a);
            
            int l = 0;
            int r = n - 1;
            long x = 0;
            long ans = 0;
            
            while (l < r) {
                long need = a[r] - x;
                
                if (a[l] < need) {
                    x += a[l];
                    ans += a[l];
                    a[l] = 0;
                    l++;
                } else if (a[l] == need) {
                    ans += a[l];
                    ans++;
                    x = 0;
                    a[l] = 0;
                    a[r] = 0;
                    l++;
                    r--;
                } else {
                    a[l] -= need;
                    ans += need;
                    ans++;
                    x = 0;
                    a[r] = 0;
                    r--;
                }
            }
            
            if (l == r) {
                long rem = a[l];
                if (rem == 1 && x == 0) {
                    ans++;
                } else if (rem > 0) {
                    long c = (rem - x) / 2;
                    ans += c;
                    ans++;
                    
                    long remAfter = rem - c - (x + c);
                    ans += remAfter; 
                }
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
        
        long nl() throws IOException {
            return Long.parseLong(nxt());
        }
    }
}