import java.io.*;
import java.util.*;

public class Q1374C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String line = br.readLine();
        if (line == null) return;
        int t = Integer.parseInt(line.trim());

        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            String s = br.readLine().trim();

            int balance = 0;
            int moves = 0;

            for (int i = 0; i < n; i++) {
                char c = s.charAt(i);
                if (c == '(') {
                    balance++;
                } else {
                    if (balance > 0) {
                        balance--;
                    } else {
                        moves++;
                    }
                }
            }

            sb.append(moves).append("\n");
        }

        System.out.print(sb);
    }
}