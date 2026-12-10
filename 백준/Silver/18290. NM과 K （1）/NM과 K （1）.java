import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n, m, k;
    static int[][] arr;
    static boolean[][] visited;
    static int max = Integer.MIN_VALUE;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());

        arr = new int[n][m];
        visited = new boolean[n][m];

        for (int r = 0; r < n; r++) {
            st = new StringTokenizer(br.readLine());
            for (int c = 0; c < m; c++) {
                arr[r][c] = Integer.parseInt(st.nextToken());
            }
        }

        func(0, 0, 0);
        System.out.println(max);
    }

    static void func(int start, int count, int sum) {
        if (count == k) {
            max = Math.max(max, sum);
            return;
        }

        int needed = k - count;

        for (int idx = start; idx <= n * m - needed; idx++) {
            int r = idx / m;
            int c = idx % m;

            if (r > 0 && visited[r - 1][c]) continue;
            if (c > 0 && visited[r][c - 1]) continue;

            visited[r][c] = true;
            func(idx + 1, count + 1, sum + arr[r][c]);
            visited[r][c] = false;
        }
    }
}