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
        char[][] map = new char[r][c];
        for (int i = 0; i < r; i++) {
            map[i] = br.readLine().toCharArray();
        }
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        char[][] answer = new char[r][c];
        int minR = r;
        int maxR = -1;
        int minC = c;
        int maxC = -1;
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                if(map[i][j] == 'X'){
                    int num = 0;
                    for(int k = 0; k < 4; k++){
                        int nr = i + dr[k];
                        int nc = j + dc[k];
                        if(nr >= 0 && nr < r && nc >= 0 && nc < c){
                            if(map[nr][nc] == '.'){
                                num++;
                            }
                        }else {
                            num++;
                        }
                    }
                    if(num >= 3){
                        answer[i][j] = '.';
                    } else {
                        answer[i][j] = 'X';
                        minR = Math.min(minR, i);
                        maxR = Math.max(maxR, i);
                        minC = Math.min(minC, j);
                        maxC = Math.max(maxC, j);
                    }
                } else {
                    answer[i][j] = '.';
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i = minR; i <= maxR; i++){
            for(int j = minC; j <= maxC; j++){
                sb.append(answer[i][j]);
            }
            sb.append("\n");
        }
        System.out.println(sb);
    }
}