import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        String s = br.readLine();

        int[] dr = {1, 0, -1, 0};
        int[] dc = {0, -1, 0, 1};

        int dir = 0;
        int nr = 50;
        int nc = 50;

        int minR = nr;
        int maxR = nr;
        int minC = nc;
        int maxC = nc;

        boolean[][] visited = new boolean[101][101];
        visited[nr][nc] = true;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (ch == 'R') {
                dir = (dir + 1) % 4;
            } else if (ch == 'L') {
                dir = (dir + 3) % 4;
            } else {
                nr += dr[dir];
                nc += dc[dir];

                visited[nr][nc] = true;

                minR = Math.min(minR, nr);
                maxR = Math.max(maxR, nr);
                minC = Math.min(minC, nc);
                maxC = Math.max(maxC, nc);
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = minR; i <= maxR; i++) {
            for (int j = minC; j <= maxC; j++) {
                sb.append(visited[i][j] ? '.' : '#');
            }
            sb.append("\n");
        }

        System.out.print(sb);
    }
}