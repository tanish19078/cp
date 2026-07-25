import java.util.*;

public class Q1845A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int x = sc.nextInt();
            
            // If 1 is available, use it
            if (x != 1) {
                System.out.println("YES");
                System.out.println(n);
                for (int i = 0; i < n; i++) {
                    System.out.print(1 + " ");
                }
                System.out.println();
                continue;
            }
    
            if (k == 1 || (k == 2 && n % 2 == 1) || n == 1) {
                System.out.println("NO");
                continue;
            }
            
            // Now we can always form the number
            System.out.println("YES");
            
            if (n % 2 == 0) {
                // All 2s
                System.out.println(n / 2);
                for (int i = 0; i < n / 2; i++) {
                    System.out.print(2 + " ");
                }
            } else {
                // One 3 and rest 2s (k must be >= 3 here)
                System.out.println((n - 3) / 2 + 1);
                System.out.print(3 + " ");
                for (int i = 0; i < (n - 3) / 2; i++) {
                    System.out.print(2 + " ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}