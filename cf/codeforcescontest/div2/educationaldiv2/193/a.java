/*
max card would be n+1
initial start is from 2 and upto n+1
we say a win occurs if last card is prime
*/
import java.util.*;
public class a {
static boolean isPrime(int n) {
    if (n <= 1) return false;
    for (int i = 2; i * i <= n; i++) {
        if (n % i == 0) return false;
    }
    return true;
}
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while (t-- > 0) {
        int n = sc.nextInt();
        int lastCard = n + 1;
        if (isPrime(lastCard)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}

    }
