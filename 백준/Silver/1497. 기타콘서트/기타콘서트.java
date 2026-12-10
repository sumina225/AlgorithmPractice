import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static long[] guitarMasks;
    static long target;
    static int min;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        guitarMasks = new long[n];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            st.nextToken(); // 기타 이름
            String songs = st.nextToken();

            for (int j = 0; j < m; j++) {
                if (songs.charAt(j) == 'Y') {
                    guitarMasks[i] |= 1L << j;
                }
            }

            target |= guitarMasks[i];
        }

        if (target == 0) {
            System.out.println(-1);
            return;
        }

        min = n; // 모든 기타를 고르면 목표를 달성할 수 있음
        func(0, 0L, 0);
        System.out.println(min);
    }

    static void func(int start, long played, int count) {
        if (count >= min) {
            return;
        }

        if (played == target) {
            min = count;
            return;
        }

        for (int i = start; i < n; i++) {
            long nextPlayed = played | guitarMasks[i];

            if (nextPlayed == played) {
                continue;
            }

            func(i + 1, nextPlayed, count + 1);
        }
    }
}