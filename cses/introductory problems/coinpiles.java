import java.io.*;
import java.util.StringTokenizer;

public class coinpiles {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        
        int t = Integer.parseInt(br.readLine().trim());
        
        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long a = Long.parseLong(st.nextToken());
            long b = Long.parseLong(st.nextToken());
            
            if ((a + b) % 3 == 0 && a <= 2 * b && b <= 2 * a) {
                bw.write("YES\n");
            } else {
                bw.write("NO\n");
            }
        }
        
        bw.flush();
        bw.close();
        br.close();
    }
}