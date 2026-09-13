import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class e {

    static int[][] trie = new int[9000005][2];
    static int nodeCount = 0;

    public static void main(String[] args) throws IOException {
        FastReader scanner = new FastReader();
        int t = scanner.nextInt();
        
        while (t-- > 0) {
            int n = scanner.nextInt();
            
            for (int i = 0; i <= nodeCount; i++) {
                trie[i][0] = 0;
                trie[i][1] = 0;
            }
            nodeCount = 0;
            
            int maxXor = 0;
            
            for (int i = 0; i < n; i++) {
                int val = scanner.nextInt();
                
                if (i > 0) {
                    int curr = 0;
                    int currentXor = 0;
                    for (int j = 29; j >= 0; j--) {
                        int bit = (val >> j) & 1;
                        int opposite = 1 - bit;
                        
                        if (trie[curr][opposite] != 0) {
                            currentXor |= (1 << j);
                            curr = trie[curr][opposite];
                        } else {
                            curr = trie[curr][bit];
                        }
                    }
                    maxXor = Math.max(maxXor, currentXor);
                }
                
                int curr = 0;
                for (int j = 29; j >= 0; j--) {
                    int bit = (val >> j) & 1;
                    if (trie[curr][bit] == 0) {
                        trie[curr][bit] = ++nodeCount;
                    }
                    curr = trie[curr][bit];
                }
            }
            
            System.out.println(maxXor);
        }
    }

    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        public FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    String line = br.readLine();
                    if (line == null) return null;
                    st = new StringTokenizer(line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }
    }
}