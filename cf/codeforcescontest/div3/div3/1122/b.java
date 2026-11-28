import java.util.*;

public class b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        while (t-- > 0) {
            long a = sc.nextLong();
            long b = sc.nextLong();
            long c = sc.nextLong();
            // either alice takes all or zero 
            long ans = Math.max(Math.abs(a - b), Math.abs(a + c - b));
            
            System.out.println(ans);
        }
    }
}