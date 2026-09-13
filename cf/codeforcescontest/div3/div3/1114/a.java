import java.util.Scanner;

public class a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        
        int t = sc.nextInt();
        while (t-- > 0) {
            int[] arr = new int[3];
            arr[0] = sc.nextInt();
            arr[1] = sc.nextInt();
            arr[2] = sc.nextInt();
            
            int rounds = 0;
            
            while (arr[0] != arr[1] && arr[1] != arr[2] && arr[0] != arr[2]) {
                rounds++;
                
                int maxIdx = 0;
                int minIdx = 0;
                
                for (int i = 1; i < 3; i++) {
                    if (arr[i] > arr[maxIdx]) {
                        maxIdx = i;
                    }
                    if (arr[i] < arr[minIdx]) {
                        minIdx = i;
                    }
                }
                
                arr[maxIdx]--;
                arr[minIdx]++;
            }
            
            System.out.println(rounds);
        }
        sc.close();
    }
}