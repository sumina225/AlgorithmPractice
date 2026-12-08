import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static int[][] cost;
    static boolean[] visited;
    static int min = Integer.MAX_VALUE;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        n = Integer.parseInt(br.readLine());
        cost = new int[n][n];
        visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                cost[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        visited[0] = true;
        dfs(0, 0, 0);
        System.out.println(min);
    }

    static void dfs(int current, int depth, int sum) {
        if (sum >= min) {
            return;
        }

        if (depth == n - 1) {
            if (cost[current][0] != 0) {
                min = Math.min(min, sum + cost[current][0]);
            }
            return;
        }

        for (int next = 1; next < n; next++) {
            if (visited[next] || cost[current][next] == 0) {
                continue;
            }

            visited[next] = true;
            dfs(next, depth + 1, sum + cost[current][next]);
            visited[next] = false;
        }
    }
}