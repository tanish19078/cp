import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Q451B {
    public static void main(String[] args) {
        FS sc = new FS();
        int n = sc.ni();
        if (n == -1) return;
        
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.ni();
        }
        
        int l = -1, r = -1;
        for (int i = 0; i < n - 1; i++) {
            if (a[i] > a[i + 1]) {
                l = i;
                break;
            }
        }
        
        if (l == -1) {
            System.out.println("yes\n1 1");
            return;
        }
        
        for (int i = n - 1; i > 0; i--) {
            if (a[i] < a[i - 1]) {
                r = i;
                break;
            }
        }
        
        for (int i = l, j = r; i < j; i++, j--) {
            int t = a[i];
            a[i] = a[j];
            a[j] = t;
        }
        
        boolean ok = true;
        for (int i = 0; i < n - 1; i++) {
            if (a[i] > a[i + 1]) {
                ok = false;
                break;
            }
        }
        
        if (ok) {
            System.out.println("yes\n" + (l + 1) + " " + (r + 1));
        } else {
            System.out.println("no");
        }
    }
    
    static class FS {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");
        
        String nxt() {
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
            String res = nxt();
            if (res == null) return -1;
            return Integer.parseInt(res);
        }
    }
}