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
        int x = Integer.parseInt(st.nextToken());
        int y = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        int[][] arr = new int[n][m];
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < m; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        st = new StringTokenizer(br.readLine());
        int[] dr = {0, 0, -1, 1};
        int[] dc = {1, -1, 0, 0};
        int top = 0;
        int bottom = 0;
        int west = 0;
        int east = 0;
        int north = 0;
        int south = 0;
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < k; i++) {
            int num = Integer.parseInt(st.nextToken()) - 1;
            int nr = x + dr[num];
            int nc = y + dc[num];
            if(nr >= 0 && nr < n && nc >= 0 && nc < m) {
                if(num == 0){
                    int temp = top;
                    top = west;
                    west = bottom;
                    bottom = east;
                    east = temp;
                } else if(num == 1){
                    int temp = top;
                    top = east;
                    east = bottom;
                    bottom = west;
                    west = temp;
                } else if(num == 2){
                    int temp = top;
                    top = south;
                    south = bottom;
                    bottom = north;
                    north = temp;
                } else {
                    int temp = top;
                    top = north;
                    north = bottom;
                    bottom = south;
                    south = temp;
                }
                if(arr[nr][nc] == 0) {
                    arr[nr][nc] = bottom;
                } else {
                    bottom = arr[nr][nc];
                    arr[nr][nc] = 0;
                }
                x = nr;
                y = nc;
                sb.append(top).append("\n");
            }

        }
        System.out.println(sb);
    }
}