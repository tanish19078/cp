import java.io.*;
import java.util.*;

public class Q1876A {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder output = new StringBuilder();
        
        while (t-- > 0) {
            String[] firstLine = br.readLine().split(" ");
            int n = Integer.parseInt(firstLine[0]);
            int p = Integer.parseInt(firstLine[1]);
            
            int[] a = new int[n];
            int[] b = new int[n];
            
            String[] aStr = br.readLine().split(" ");
            String[] bStr = br.readLine().split(" ");
            
            for (int i = 0; i < n; i++) {
                a[i] = Integer.parseInt(aStr[i]);
                b[i] = Integer.parseInt(bStr[i]);
            }
            
            output.append(minCost(n, p, a, b)).append("\n");
        }
        
        System.out.print(output);
    }
    
    private static long minCost(int n, int p, int[] a, int[] b) {
        List<int[]> residents = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            residents.add(new int[]{a[i], b[i]});
        }
        
        residents.sort((x, y) -> Integer.compare(x[1], y[1]));
        
        long cost = p;
        int informed = 1;
        
        for (int[] resident : residents) {
            if (informed >= n) break;
            
            int canShare = resident[0];
            int shareCost = resident[1];
            
            if (shareCost >= p) {
                cost += (long) (n - informed) * p;
                break;
            }
            
            int willShare = Math.min(canShare, n - informed);
            cost += (long) willShare * shareCost;
            informed += willShare;
        }
        
        return cost;
    }
}