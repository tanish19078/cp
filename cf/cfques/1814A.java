import java.util.*;

class Main{
    public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		int t = scanner.nextInt(); 
		while (t-- > 0) {
                        long n = scanner.nextLong();
            long k = scanner.nextLong();
            // 2.x+k.y=n;
            //take y=0 or y=1
            if(n%2==0 || (n-k)%2==0){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
    }
}}