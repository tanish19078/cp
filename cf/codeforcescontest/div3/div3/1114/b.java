import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class b {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;
        
        int t = Integer.parseInt(line.trim());
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            String s = br.readLine().trim();
            char[] arr = s.toCharArray();
            
            int orig = 1;
            for (int i = 0; i < n - 1; i++) {
                if (arr[i] != arr[i + 1]) {
                    orig++;
                }
            }
            
            int minD = 0;
            for (int i = 1; i < n - 1; i++) {
                int before = (arr[i - 1] != arr[i] ? 1 : 0) + (arr[i] != arr[i + 1] ? 1 : 0);
                int after = (arr[i - 1] != arr[i + 1] ? 1 : 0);
                int d = after - before;
                
                if (d < minD) {
                    minD = d;
                }
            }
            
            sb.append(orig + minD).append("\n");
        }
        
        System.out.print(sb);
    }
}