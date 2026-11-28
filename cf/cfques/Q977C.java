import java.io.*;
import java.util.*;

public class Q977C {
    public static void main(String[] args) throws IOException {
        FS sc = new FS();
        String nStr = sc.nxt();
        if (nStr == null) return;
        int n = Integer.parseInt(nStr);
        int k = sc.ni();
        
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.ni();
        }
        
        Arrays.sort(a);
        
        if (k == 0) {
            if (a[0] > 1) {
                System.out.println(1);
            } else {
                System.out.println("-1");
            }
        } else {
            int ans = a[k - 1];
            if (k < n && a[k] == ans) {
                System.out.println("-1");
            } else {
                System.out.println(ans);
            }
        }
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