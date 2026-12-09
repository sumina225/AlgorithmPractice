import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int[][][] dp = new int[6][6][3];
        dp[0][0][0] = 1; // 아직 한 문제도 찍지 않은 경우

        for (int depth = 0; depth < 10; depth++) {
            int correct = Integer.parseInt(st.nextToken());
            int[][][] next = new int[6][6][3];

            for (int score = 0; score <= 5; score++) {
                for (int last = 0; last <= 5; last++) {
                    for (int streak = 0; streak <= 2; streak++) {
                        int ways = dp[score][last][streak];
                        if (ways == 0) {
                            continue;
                        }

                        for (int pick = 1; pick <= 5; pick++) {
                            if (pick == last && streak == 2) {
                                continue;
                            }

                            int nextScore = Math.min(5, score + (pick == correct ? 1 : 0));
                            int nextStreak = pick == last ? streak + 1 : 1;
                            next[nextScore][pick][nextStreak] += ways;
                        }
                    }
                }
            }

            dp = next;
        }

        int count = 0;
        for (int last = 1; last <= 5; last++) {
            for (int streak = 1; streak <= 2; streak++) {
                count += dp[5][last][streak];
            }
        }

        System.out.println(count);
    }
}