import java.util.*;
import java.io.*;

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);
        
        int n = Integer.parseInt(br.readLine());
        
        int[][] laptops = new int[n][2];
        
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            laptops[i][0] = Integer.parseInt(st.nextToken());
            laptops[i][1] = Integer.parseInt(st.nextToken());
        }
        
        Arrays.sort(laptops, (a, b) -> a[0] - b[0]);
        
        boolean found = false;
        
        for (int i = 1; i < n; i++) {
            if (laptops[i][1] < laptops[i-1][1]) {
                found = true;
                break;
            }
        }
        
        out.println(found ? "Happy Alex" : "Poor Alex");
        
        out.flush();
        out.close();
    }
}