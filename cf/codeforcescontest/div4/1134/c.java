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
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.ni();
            }
            
            shuffle(a);
            Arrays.sort(a);
            
            int[] ans = new int[n];
            int l = 0;
            int r = n - 1;
            int k = 0;
            int count = 0;
            
            for (int i = 0; i < n; i++) {
                if (i == 0 || a[i] != a[i - 1]) {
                    count = 1;
                } else {
                    count++;
                }
                
                if (count == 1) {
                    ans[l++] = a[i];
                    k++;
                } else if (count == 2) {
                    ans[r--] = a[i];
                    k++;
                } else {
                    ans[l++] = a[i];
                }
            }
            
            sb.append(k).append("\n");
            for (int i = 0; i < n; i++) {
                sb.append(ans[i]).append(" ");
            }
            sb.append("\n");
        }
        
        System.out.print(sb);
    }
    
    static void shuffle(int[] a) {
        for (int i = 0; i < a.length; i++) {
            int idx = (int) (Math.random() * a.length);
            int temp = a[i];
            a[i] = a[idx];
            a[idx] = temp;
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