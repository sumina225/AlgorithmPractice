import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int maxMoves = Math.min(n, m);
        int limit = Math.min(n, 2 * maxMoves);
        int[] snow = new int[limit + 1];

        st = new StringTokenizer(br.readLine());
        for (int pos = 1; pos <= limit; pos++) {
            snow[pos] = Integer.parseInt(st.nextToken());
        }

        int[] current = new int[limit + 1];
        int[] next = new int[limit + 1];
        current[0] = 1;
        int answer = 1;

        for (int time = 0; time <= maxMoves; time++) {
            Arrays.fill(next, 0);

            for (int pos = 0; pos <= limit; pos++) {
                int size = current[pos];
                if (size == 0) {
                    continue;
                }
                if (time == maxMoves || pos == n) {
                    answer = Math.max(answer, size);
                    continue;
                }

                if (pos + 1 <= limit) {
                    next[pos + 1] = Math.max(next[pos + 1], size + snow[pos + 1]);
                }
                if (pos + 2 <= limit) {
                    next[pos + 2] = Math.max(next[pos + 2], size / 2 + snow[pos + 2]);
                }
            }

            int[] temp = current;
            current = next;
            next = temp;
        }

        System.out.println(answer);
    }
}