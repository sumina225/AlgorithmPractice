
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[][] arr = new int[102][102];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            int x1 = Integer.parseInt(st.nextToken());
            int y1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());
            int y2 = Integer.parseInt(st.nextToken());

            arr[x1][y1]++;
            arr[x2 + 1][y1]--;
            arr[x1][y2 + 1]--;
            arr[x2 + 1][y2 + 1]++;
        }

        int ans = 0;

        for (int i = 1; i <= 100; i++) {
            for (int j = 1; j <= 100; j++) {
                arr[i][j] += arr[i - 1][j]
                           + arr[i][j - 1]
                           - arr[i - 1][j - 1];

                if (arr[i][j] > m) {
                    ans++;
                }
            }
        }

        System.out.println(ans);
    }
}
