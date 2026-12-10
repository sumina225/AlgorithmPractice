import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static int m;
    static int k;
    static int[][] arr;
    static boolean[][] visited;
    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, 1, 0, -1};
    static int max = Integer.MIN_VALUE;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        arr = new int[n][m];
        visited = new boolean[n][m];
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < m; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        func(0, 0);
        System.out.println(max);
    }

    static void func(int count, int sum){
        if(count == k) {
            max = Math.max(max, sum);
            return;
        }
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                boolean flag = true;
                for(int d = 0; d < 4; d++) {
                    int nr = i + dr[d];
                    int nc = j + dc[d];
                    if(nr >= 0 && nr < n && nc >= 0 && nc < m && visited[nr][nc]) {
                        flag = false;
                        break;
                    }
                }
                if(flag) {
                    if(!visited[i][j]) {
                        visited[i][j] = true;
                        func(count + 1, sum + arr[i][j]);
                        visited[i][j] = false;
                    }
                }
            }
        }
    }
}