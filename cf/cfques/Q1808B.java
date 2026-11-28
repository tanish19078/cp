import java.io.*;
import java.util.*;

public class Q1808B {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int t = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.ni();
            int m = sc.ni();
            
            int[][] cols = new int[m][n];
            
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    cols[j][i] = sc.ni();
                }
            }
            
            long totalWinnings = 0;
            
            for (int j = 0; j < m; j++) {
                Arrays.sort(cols[j]);
                for (int i = 0; i < n; i++) {
                    totalWinnings += (long) cols[j][i] * (2L * i - n + 1);
                }
            }
            
            sb.append(totalWinnings).append("\n");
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