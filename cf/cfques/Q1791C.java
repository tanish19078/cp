import java.util.Scanner;

public class Q1791C{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        
        for (int i = 0; i < t; i++) {
            int n = scanner.nextInt();
            String s = scanner.next();
            
            int left = 0;
            int right = n - 1;
            
            while (left < right && 
                   ((s.charAt(left) == '0' && s.charAt(right) == '1') || 
                    (s.charAt(left) == '1' && s.charAt(right) == '0'))) {
                left++;
                right--;
            }
            
            System.out.println(right - left + 1);
        }
        
        scanner.close();
    }
}