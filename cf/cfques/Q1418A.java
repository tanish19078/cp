import java.util.*;

public class Q1418A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            long x = sc.nextLong();
            long y = sc.nextLong();
            long k = sc.nextLong();
            
            long need = k + k * y;
        
            long trades = (need - 3 + x) / (x - 1);
            
            trades += k;
            
            System.out.println(trades);
        }
        sc.close();
    }
}