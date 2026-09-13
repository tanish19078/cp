import java.util.*;

public class Q1506C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        
        while (t-- > 0) {
            String a = sc.nextLine();
            String b = sc.nextLine();
            int max = 0;
            
            for (int i = 0; i < a.length(); i++) {
                for (int j = 0; j < b.length(); j++) {
                    int k = 0;
                    while (i + k < a.length() && j + k < b.length() && 
                           a.charAt(i + k) == b.charAt(j + k)) {
                        k++;
                    }
                    max = Math.max(max, k);
                }
            }
            
            System.out.println(a.length() + b.length() - 2 * max);
        }
        sc.close();
    }
}