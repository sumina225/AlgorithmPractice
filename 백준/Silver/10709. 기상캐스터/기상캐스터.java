import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int h = Integer.parseInt(st.nextToken());
        int w = Integer.parseInt(st.nextToken());
        int[][] map = new int[h][w];
        for(int i = 0; i < h; i++){
            Arrays.fill(map[i], -1);
        }
        for(int i = 0; i < h; i++){
            String s = br.readLine();
            int index = -1;
            for(int j = 0; j < w; j++){
                if(s.charAt(j) == 'c'){
                    map[i][j] = 0;
                    index = j;
                } else if(index != -1){
                    map[i][j] = j-index;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < h; i++){
            for(int j = 0; j < w; j++){
                sb.append(map[i][j]).append(" ");
            }
            sb.append("\n");
        }
        System.out.println(sb);
    }
}
