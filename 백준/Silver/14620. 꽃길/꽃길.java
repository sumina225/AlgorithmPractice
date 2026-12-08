import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static int[][] arr;
    static int min = Integer.MAX_VALUE;
    static boolean[][] visited;
    static int[] dr = {-1, 0, 1, 0, 0};
    static int[] dc = {0, 1, 0, -1, 0};
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        arr = new int[n][n];
        visited = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        func(0, 0,0);
        System.out.println(min);

    }

    static void func(int start, int sum, int count) {
        if (count == 3) {
            min = Math.min(min, sum);
            return;
        }

        int width = n - 2;
        int size = width * width;

        for (int index = start; index < size; index++) {
            int row = index / width + 1;
            int col = index % width + 1;

            int cost = 0;
            boolean canPlant = true;

            for (int k = 0; k < 5; k++) {
                int nr = row + dr[k];
                int nc = col + dc[k];

                if (visited[nr][nc]) {
                    canPlant = false;
                    break;
                }

                cost += arr[nr][nc];
            }

            if (!canPlant) {
                continue;
            }

            for (int k = 0; k < 5; k++) {
                visited[row + dr[k]][col + dc[k]] = true;
            }

            func(index + 1, sum + cost, count + 1);

            for (int k = 0; k < 5; k++) {
                visited[row + dr[k]][col + dc[k]] = false;
            }
        }
    }
}