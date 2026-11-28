import java.io.*;
import java.util.*;

public class Q1872D {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            long n = sc.nl();
            long x = sc.nl();
            long y = sc.nl();
            
            long lcm = (x / gcd(x, y)) * y;
            
            long both = n / lcm; 
            long nx = (n / x) - both; 
            long ny = (n / y) - both; 
            
            long sumX = nx * (n + (n - nx + 1)) / 2;
            
        long sumY = ny * (1 + ny) / 2;
            
            sb.append(sumX - sumY).append("\n");
        }
        
        System.out.print(sb);
    }
    
    static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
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
        
        long nl() throws IOException {
            return Long.parseLong(nxt());
        }
    }
}