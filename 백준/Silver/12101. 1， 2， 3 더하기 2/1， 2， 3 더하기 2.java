import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int[] dp = new int[n + 1];
        dp[0] = 1;

        for (int sum = 1; sum <= n; sum++) {
            for (int num = 1; num <= 3 && num <= sum; num++) {
                dp[sum] += dp[sum - num];
            }
        }

        if (k > dp[n]) {
            System.out.println(-1);
            return;
        }

        StringBuilder sb = new StringBuilder();
        int remaining = n;

        while (remaining > 0) {
            for (int num = 1; num <= 3 && num <= remaining; num++) {
                int ways = dp[remaining - num];

                if (k > ways) {
                    k -= ways;
                    continue;
                }

                if (sb.length() > 0) {
                    sb.append('+');
                }
                sb.append(num);
                remaining -= num;
                break;
            }
        }

        System.out.println(sb);
    }
}