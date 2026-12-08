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
        func(0, 0);
        System.out.println(min);

    }

    static void func(int sum, int count){
        if(count == 3){
            min = Math.min(min, sum);
            return;
        }
        for(int i = 1; i < n-1; i++){
            for(int j = 1; j < n-1; j++){
                boolean flag = true;
                for(int k = 0; k < 5; k++){
                    int nr = i + dr[k];
                    int nc = j + dc[k];
                    if(visited[nr][nc]){
                        flag = false;
                        break;
                    }
                }
                if(flag){
                    int plus = 0;
                    for(int k = 0; k < 5; k++){
                        int nr = i + dr[k];
                        int nc = j + dc[k];
                        plus += arr[nr][nc];
                        if(!visited[nr][nc]){
                            visited[nr][nc] = true;
                        }
                    }
                    func(sum + plus, count+1);
                    for(int k = 0; k < 5; k++){
                        int nr = i + dr[k];
                        int nc = j + dc[k];
                        visited[nr][nc] = false;
                    }
                }
            }
        }
    }
}