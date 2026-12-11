import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static int[][] arr;
    static int maxBroken;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        arr = new int[n][2];

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
        }

        func(0, 0);
        System.out.println(maxBroken);
    }

    static void func(int start, int broken) {
        if (start == n) {
            maxBroken = Math.max(maxBroken, broken);
            return;
        }
        if (arr[start][0] <= 0 || broken == n - 1) {
            func(start + 1, broken);
            return;
        }

        for (int i = 0; i < n; i++) {
            if (i == start || arr[i][0] <= 0) {
                continue;
            }

            arr[start][0] -= arr[i][1];
            arr[i][0] -= arr[start][1];

            int newlyBroken = 0;
            if (arr[start][0] <= 0) {
                newlyBroken++;
            }
            if (arr[i][0] <= 0) {
                newlyBroken++;
            }

            func(start + 1, broken + newlyBroken);

            arr[start][0] += arr[i][1];
            arr[i][0] += arr[start][1];
        }
    }
}