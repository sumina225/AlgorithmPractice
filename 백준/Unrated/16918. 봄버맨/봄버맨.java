import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static class Pair {
        boolean state;
        int time;
        Pair(boolean state, int time) {
            this.state = state;
            this.time = time;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());
        Pair[][] p = new Pair[r][c];
        for (int i = 0; i < r; i++) {
            String s = br.readLine();
            for (int j = 0; j < c; j++) {
                p[i][j] = new Pair(s.charAt(j) == 'O', 0);
            }
        }
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        for(int i = 2; i <= n; i++){
            if(i % 2 == 0) {
                for(int j = 0; j < r; j++) {
                    for(int k = 0; k < c; k++) {
                        if(!p[j][k].state) {
                            p[j][k].state = true;
                            p[j][k].time = i;
                        }
                    }
                }
            } else {
                List<int[]> list = new ArrayList<>();
                for(int j = 0; j < r; j++){
                    for(int k = 0; k < c; k++) {
                        if(p[j][k].state && i - p[j][k].time == 3) {
                            list.add(new int[]{j, k});
                            for(int l = 0; l < 4; l++) {
                                int nr = j + dr[l];
                                int nc = k + dc[l];
                                if(nr >= 0 && nr < r && nc >= 0 && nc < c) {
                                    list.add(new int[]{nr, nc});
                                }
                            }
                        }
                    }
                }
                for(int[] l : list) {
                    p[l[0]][l[1]].state = false;
                    p[l[0]][l[1]].time = 0;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                sb.append(p[i][j].state ? "O" : ".");
            }
            sb.append("\n");
        }
        System.out.println(sb);


    }
}