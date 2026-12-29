import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int[][] nums = new int[n][n];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                nums[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        boolean[][] visited = new boolean[n][n];
        visited[n-1][0] = true;
        visited[n-1][1] = true;
        visited[n-2][0] = true;
        visited[n-2][1] = true;
        int[] dr = {0, -1, -1, -1, 0, 1, 1, 1};
        int[] dc = {-1, -1, 0, 1, 1, 1, 0, -1};
        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int d = Integer.parseInt(st.nextToken()) - 1;
            int s = Integer.parseInt(st.nextToken()) % n;
            boolean[][] temp = new boolean[n][n];
            for(int j = 0; j < n; j++) {
                for(int k = 0; k <n; k++) {
                    if(visited[j][k]) {
                        if(i != 0){
                            nums[j][k] -= 2;
                        }
                        int nr = (j + dr[d]*s + n) % n;
                        int nc = (k + dc[d]*s + n) % n;
                        temp[nr][nc] = true;
                        nums[nr][nc]++;
                    }
                }
            }
            for(int j = 0; j < n; j++) {
                for(int k = 0; k < n; k++) {
                    if(temp[j][k]) {
                        visited[j][k] = false;
                        for(int l = 1; l < 8; l += 2){
                            int nr = j + dr[l];
                            int nc = k + dc[l];
                            if(nr >= 0 && nr < n && nc >= 0 && nc < n && nums[nr][nc] > 0) {
                                nums[j][k]++;
                            }
                        }
                    } else if(nums[j][k] >= 2){
                        visited[j][k] = true;
                    } else {
                        visited[j][k] = false;
                    }
                }
            }
        }
        int ans = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if (visited[i][j]) {
                    nums[i][j] -= 2;
                }
                ans += nums[i][j];
            }
        }
        System.out.println(ans);
    }
}