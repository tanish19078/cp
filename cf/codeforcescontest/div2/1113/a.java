import java.util.Scanner;

public class a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        while (t-- > 0) {
            String s = sc.next();
            
            String result = s.replaceFirst("0", "").replaceFirst("1", "");
            
            System.out.println(result);
        }
        
        sc.close();
    }
}