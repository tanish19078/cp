import java.io.*;
import java.util.*;

public class Q1155A {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        
        String nStr = sc.nxt();
        if (nStr == null) return;
        int n = Integer.parseInt(nStr);
        String s = sc.nxt();
        
        for (int i = 0; i < n - 1; i++) {
            if (s.charAt(i) > s.charAt(i + 1)) {
                System.out.println("YES");
                System.out.println((i + 1) + " " + (i + 2));
                return;
            }
        }
        
        System.out.println("NO");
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
    }
}