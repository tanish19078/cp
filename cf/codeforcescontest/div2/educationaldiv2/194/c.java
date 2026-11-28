import java.io.*;
import java.util.*;

public class c {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String tsStr = sc.nxt();
        if (tsStr == null) return;
        int qrTNum = Integer.parseInt(tsStr);
        
        StringBuilder sb = new StringBuilder();
        
        while (qrTNum-- > 0) {
            long x = sc.nl();
            long y = sc.nl();
            
            long S = x + y;
            
            if (S == 0) {
                sb.append("0 0\n");
                continue;
            }
            
            long targetY = 0;
            for (int i = 60; i >= 0; i--) {
                long bit = 1L << i;
                
                if ((S & bit) != 0) {
                    long maxIfZero = targetY + (S & (bit - 1));
                    if (maxIfZero < y) {
                        targetY |= bit;
                    }
                }
            }
            
            long ops = targetY - y;
            sb.append(S).append(" ").append(ops).append("\n");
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
        
        long nl() throws IOException {
            return Long.parseLong(nxt());
        }
    }
}