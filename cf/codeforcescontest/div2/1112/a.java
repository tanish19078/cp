import java.util.Scanner;

public class a {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        if (!scanner.hasNextInt()) return;
        int t = scanner.nextInt();
        
        while (t-- > 0) {
            int n = scanner.nextInt();
            
            int max_even = -1;
            int min_odd = Integer.MAX_VALUE;
            
            for (int i = 0; i < n; i++) {
                int w = scanner.nextInt();
                
                if (i % 2 != 0) {
                    max_even = Math.max(max_even, w);
                } else {
                    min_odd = Math.min(min_odd, w);
                }
            }
            
            if (n % 2 != 0) {
                System.out.println("NO");
            } else {
                if (max_even < min_odd - 1) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
            }
        }
        
        scanner.close();
    }
}