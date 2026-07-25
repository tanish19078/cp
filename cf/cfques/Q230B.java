import java.io.*;
import java.util.*;

public class Q230B {
    static final int MAX = 1000000; 
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String[] nums = br.readLine().split(" ");

        boolean[] isPrime = new boolean[MAX + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        
        for (int i = 2; i * i <= MAX; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= MAX; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        
        StringBuilder output = new StringBuilder();
        
        for (int i = 0; i < n; i++) {
            long x = Long.parseLong(nums[i]);
            
            long sqrt = (long)Math.sqrt(x);
    
            if (sqrt * sqrt == x && isPrime[(int)sqrt]) {
                output.append("YES\n");
            } else {
                output.append("NO\n");
            }
        }
        
        System.out.print(output);
    }
}