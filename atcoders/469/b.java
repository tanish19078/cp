import java.util.*;

public class b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        sc.nextLine(); 
        String S = sc.nextLine();
         int count = 0;
        
        for (int i = 0; i < N; i++) {
            if (S.charAt(i) == 'x') {
                boolean hasPersonLeft = (i > 0 && S.charAt(i - 1) == 'o');
                boolean hasPersonRight = (i < N - 1 && S.charAt(i + 1) == 'o');
                
                if (!hasPersonLeft && !hasPersonRight) {
                    count++;
                }
            }
        }
        
        System.out.println(count);
        sc.close();
    }
}