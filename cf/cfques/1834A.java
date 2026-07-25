import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        for (int i = 0; i < t; i++) {
            int n = scanner.nextInt();
            int p=0;
            int ng=0;

            for (int j = 0; j < n; j++) {
                int val = scanner.nextInt();
                if (val == -1) {
                    ng++;
                } else {
                    p++;
                }
            }

            int op=0;
            while(p-ng<0){
                p++;
                ng--;
                op++;
            }
            if (ng%2!=0){
                op++;
            }
            System.out.println(op);
        }
        scanner.close();
    }
}
