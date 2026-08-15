package cf.codeforcescontest.div2.1116;
import java.util.*;
public class a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
        int[] arr = new int[3];
        arr[0] = a;
        arr[1] = b;
        arr[2] = c;

        // sort
        Arrays.sort(arr);
        long ans=Math.min(arr[2]-arr[0],arr[1]);
        System.out.println(ans);
        }
    }
}
