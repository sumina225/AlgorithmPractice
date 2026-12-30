import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int t = Integer.parseInt(st.nextToken());
        int[][] arr = new int[r][c];
        int[] up = new int[2];
        int[] down = new int[2];
        for (int i = 0; i < r; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < c; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
                if(arr[i][j] == -1 && up[0] == 0){
                    up[0] = i;
                    down[0] = i+1;
                }
            }
        }

        int[] dr = {0, -1, 0, 1};
        int[] dc = {1, 0, -1, 0};
        for(int i = 0; i < t; i++){
            int[][] temp = new int[r][c];
            for(int j = 0; j < r; j++){
                for(int k = 0; k < c; k++){
                    if(arr[j][k] > 0){
                        int num = arr[j][k] / 5;
                        int count = 0;
                        for(int l = 0; l < 4; l++){
                            int nr = j + dr[l];
                            int nc = k + dc[l];
                            if(nr >= 0 && nr < r && nc >= 0 && nc < c && arr[nr][nc] != -1){
                                temp[nr][nc] += num;
                                count++;
                            }
                        }
                        temp[j][k] += arr[j][k] - (num * count);
                    }
                }
            }
            temp[up[0]][up[1]] = -1;
            temp[down[0]][down[1]] = -1;
            for(int j = 0; j < r; j++){
                arr[j] = temp[j].clone();
            }
            int nowR = up[0];
            int nowC = up[1];
            int dir = 0;
            while(true){
                int nr = nowR + dr[dir];
                int nc = nowC + dc[dir];
                if(nr >= 0 && nr < r && nc >= 0 && nc < c){
                    if(arr[nr][nc] == -1){
                        break;
                    } else {
                        temp[nr][nc] = arr[nowR][nowC] == -1 ? 0 : arr[nowR][nowC];
                        nowR = nr;
                        nowC = nc;
                    }
                } else{
                    dir = (dir + 1) % 4;
                }
            }
            nowR = down[0];
            nowC = down[1];
            dir = 0;
            while(true){
                int nr = nowR + dr[dir];
                int nc = nowC + dc[dir];
                if(nr >= 0 && nr < r && nc >= 0 && nc < c){
                    if(arr[nr][nc] == -1){
                        break;
                    } else {
                        temp[nr][nc] = arr[nowR][nowC] == -1 ? 0 : arr[nowR][nowC];
                        nowR = nr;
                        nowC = nc;
                    }
                } else{
                    dir = (dir + 3) % 4;
                }
            }
            for(int j = 0; j < r; j++){
                arr[j] = temp[j].clone();
            }
        }
        int sum = 0;
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                sum += arr[i][j];
            }
        }
        System.out.println(sum + 2);
    }
}