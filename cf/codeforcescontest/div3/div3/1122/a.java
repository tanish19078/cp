import java.util.*;

public class a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            int m = Integer.MAX_VALUE;
            
            for (int i = 0; i < 3; i++) {
                m = Math.min(m, sc.nextInt());
            }
            
            System.out.println(n - m);
        }
    }
}