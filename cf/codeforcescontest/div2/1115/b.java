import java.util.*;

public class b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int tc = sc.nextInt();
        
        StringBuilder sb = new StringBuilder();
        
        while (tc-- > 0) {
            int sz = sc.nextInt();
            String st = sc.next();
            
            int z0 = 0, z1 = 0;
            int g0 = 0, g1 = 0;
            
            for (int i = 0; i < sz; i++) {
                char p = st.charAt(i);
                if (p == '0') {
                    z0++;
                    if (i == 0 || st.charAt(i - 1) == '1') g0++;
                } else {
                    z1++;
                    if (i == 0 || st.charAt(i - 1) == '0') g1++;
                }
            }
            
            if (Math.abs(z0 - z1) > 2) {
                sb.append("-1\n");
                continue;
            }
            
            int mx = -1;
            
            for (int df = -1; df <= 1; df++) {
                if (Math.abs((z0 - z1) - df) <= 1) {
                    int cl = 0;
                    if (df == 1) {
                        cl = 2 * Math.min(g0 - 1, g1) + 1;
                    } else if (df == -1) {
                        cl = 2 * Math.min(g0, g1 - 1) + 1;
                    } else {
                        cl = 2 * Math.min(g0, g1);
                    }
                    mx = Math.max(mx, cl);
                }
            }
            
            sb.append(sz - mx).append("\n");
        }
        
        System.out.print(sb);
    }
}