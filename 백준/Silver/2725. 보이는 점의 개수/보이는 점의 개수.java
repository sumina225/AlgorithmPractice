import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int[] dp = new int[1001];
        dp[1] = 3;

        for (int i = 2; i <= 1000; i++) {
            int count = 0;

            for (int j = 1; j < i; j++) {
                if (gcd(i, j) == 1) {
                    count += 2;
                }
            }

            dp[i] = dp[i - 1] + count;
        }

        int c = Integer.parseInt(br.readLine());

        for (int tc = 0; tc < c; tc++) {
            int n = Integer.parseInt(br.readLine());
            sb.append(dp[n]).append("\n");
        }

        System.out.println(sb);
    }

    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}