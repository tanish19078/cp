import java.io.*;
import java.util.*;

public class c {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int x = sc.ni();
            
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nl();
            }
            
            List<Integer> primes = new ArrayList<>(); 
            int temp = x;
            for (int i = 2; i * i <= temp; i++) {
                if (temp % i == 0) {
                    primes.add(i);
                    while (temp % i == 0) {
                        temp /= i;
                    }
                }
            }
            if (temp > 1) {
                primes.add(temp);
            }
            
            long maxCoins = 0;
            
            for (int p : primes) {
                long currentSum = 0;
                for (int i = 0; i < n; i++) {
                    if (a[i] % p == 0) {
                        currentSum += a[i];
                    }
                }
                if (currentSum > maxCoins) {
                    maxCoins = currentSum;
                }
            }
            
            sb.append(maxCoins).append("\n");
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