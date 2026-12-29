import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {

    static int r, c;
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        r = Integer.parseInt(st.nextToken());
        c = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());

        char[][] arr = new char[r][c];

        for(int i = 0; i < r; i++){
            arr[i] = br.readLine().toCharArray();
        }

        if(n == 1){

        } else if(n % 2 == 0){
            for(int i = 0; i < r; i++){
                Arrays.fill(arr[i], 'O');
            }
        } else if(n % 4 == 3){
            arr = explode(arr);
        } else {
            arr = explode(explode(arr));
        }

        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < r; i++){
            sb.append(arr[i]).append("\n");
        }

        System.out.print(sb);
    }

    static char[][] explode(char[][] arr){
        char[][] next = new char[r][c];

        for(int i = 0; i < r; i++){
            Arrays.fill(next[i], 'O');
        }

        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                if(arr[i][j] != 'O') continue;

                next[i][j] = '.';

                for(int k = 0; k < 4; k++){
                    int nr = i + dr[k];
                    int nc = j + dc[k];

                    if(nr >= 0 && nr < r && nc >= 0 && nc < c){
                        next[nr][nc] = '.';
                    }
                }
            }
        }

        return next;
    }
}