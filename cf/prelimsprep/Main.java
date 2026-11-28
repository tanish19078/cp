import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        int[] arr = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        long suml = 0;
        long sumr = 0;
        long res = 0;
        int l = 0;
        int r = n - 1;

        while (l <= r) {
            if (suml < sumr) {
                suml += arr[l];
                l++;
            } else if (suml > sumr) {
                sumr += arr[r];
                r--;
            } else {
                res = suml;
                if (l == r) break;
                suml += arr[l];
                l++;
                sumr += arr[r];
                r--;
            }
        }

        if (suml == sumr) {
            res = Math.max(res, suml);
        }

        System.out.println(res);
    }
}