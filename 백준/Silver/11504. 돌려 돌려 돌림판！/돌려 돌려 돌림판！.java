import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int t = Integer.parseInt(br.readLine());

        for (int tc = 0; tc < t; tc++) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            int x = 0;
            int y = 0;
            int mod = 1;

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < m; i++) {
                x = x * 10 + Integer.parseInt(st.nextToken());
            }

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < m; i++) {
                y = y * 10 + Integer.parseInt(st.nextToken());
            }

            int[] arr = new int[n];
            st = new StringTokenizer(br.readLine());

            for (int i = 0; i < n; i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }

            int num = 0;

            for (int i = 0; i < m; i++) {
                num = num * 10 + arr[i];

                if (i != 0) {
                    mod *= 10;
                }
            }

            int ans = 0;

            for (int i = 0; i < n; i++) {
                if (num >= x && num <= y) {
                    ans++;
                }

                num = (num % mod) * 10 + arr[(i + m) % n];
            }

            sb.append(ans).append('\n');
        }

        System.out.print(sb);
    }
}