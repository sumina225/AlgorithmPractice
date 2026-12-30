import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());

        int[][] arr = new int[r][c];
        boolean[][] visited = new boolean[r][c];

        for (int i = 0; i < r; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < c; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        Deque<Integer> air = new ArrayDeque<>();
        Deque<Integer> cheese = new ArrayDeque<>();

        air.add(0);
        visited[0][0] = true;

        int time = 0;
        int prev = 0;

        while (!air.isEmpty()) {

            // 외부 공기 탐색
            while (!air.isEmpty()) {
                int cur = air.poll();

                int cr = cur / c;
                int cc = cur % c;

                for (int i = 0; i < 4; i++) {
                    int nr = cr + dr[i];
                    int nc = cc + dc[i];

                    if (nr < 0 || nr >= r || nc < 0 || nc >= c
                            || visited[nr][nc]) continue;

                    visited[nr][nc] = true;

                    if (arr[nr][nc] == 1) {
                        cheese.add(nr * c + nc);
                    } else {
                        air.add(nr * c + nc);
                    }
                }
            }

            if (cheese.isEmpty()) break;

            prev = cheese.size();
            time++;

            // 녹은 치즈를 다음 외부 공기로 사용
            Deque<Integer> temp = air;
            air = cheese;
            cheese = temp;
        }

        System.out.println(time);
        System.out.println(prev);
    }
}