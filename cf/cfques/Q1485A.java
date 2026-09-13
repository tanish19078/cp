import java.util.Scanner;

public class Q1485A {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        
        while (t-- > 0) {
            long a = scanner.nextLong();
            long b = scanner.nextLong();
            
            System.out.println(minOperations(a, b));
        }
        scanner.close();
    }
    
    private static long minOperations(long a, long b) {
        long ans = Long.MAX_VALUE;

        for (long inc = 0; inc <= 100; inc++) {
            long bNew = b + inc;
            if (bNew == 1) continue; 
            
            long tempA = a;
            long operations = inc; 
            
            while (tempA > 0) {
                tempA = tempA / bNew;
                operations++;
            }
            
            ans = Math.min(ans, operations);
        }
        
        return ans;
    }
}