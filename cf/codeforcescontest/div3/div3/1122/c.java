import java.util.*;

public class c {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            
            int z = 0;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '0') {
                    z++;
                }
            }
            
            if (s.charAt(0) == '1') {
                System.out.println(z);
            } else {
                int ans = n;
                int c = z;
                
                for (int i = 0; i < n; i++) {
                    if (s.charAt(i) == '1') {
                        c++;
                    } else {
                        c--;
                    }
                    if (c < ans) {
                        ans = c;
                    }
                }
                
                System.out.println(ans);
            }
        }
    }
}