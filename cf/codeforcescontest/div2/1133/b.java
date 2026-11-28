import java.io.*;
import java.util.*;

public class b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            
            System.out.println("? 1 " + n);
            System.out.flush();
            int k = sc.nextInt();
            
            if (k == 0 || k == n) {
                System.out.println("! NO");
                System.out.flush();
                continue;
            }
            
            System.out.println("? 1 " + k);
            System.out.flush();
            int c = sc.nextInt();
            
            if (c == k) {
                System.out.println("! NO");
            } else {
                System.out.println("! YES");
            }
            System.out.flush();
        }
    }
}