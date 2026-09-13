import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class b {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.trim().isEmpty()) return;
        
        int tc = Integer.parseInt(line.trim());
        StringBuilder sb = new StringBuilder();
        
        while (tc-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            
            if (k > m) {
                sb.append("NO\n");
            } else {
                sb.append("YES\n");
                int val = m - k + 1;
                
                for (int i = 1; i <= n; i++) {
                    if (i % k == 0) {
                        sb.append(val);
                    } else {
                        sb.append(1);
                    }
                    
                    if (i == n) {
                        sb.append("\n");
                    } else {
                        sb.append(" ");
                    }
                }
            }
        }
        
        System.out.print(sb);
    }
}