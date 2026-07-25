import java.util.*;

public class Q1900A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            
            int emptyCount = 0;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '.') emptyCount++;
            }
            // if 3 consective dots ans=2
            if (s.contains("...")) {
                System.out.println(2);
            } else {
                System.out.println(emptyCount);
            }
        }
        sc.close();
    }
}
