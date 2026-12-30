import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {

    static class Pos{
        int r,c;
        Pos(int r,int c) {
            this.r=r;
            this.c=c;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int[][] arr = new int[r][c];
        int prev = 0;
        int time = 0;
        for (int i = 0; i < r; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < c; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
                if(arr[i][j] == 1){
                    prev++;
                }
            }
        }
        if(prev == 0){
            System.out.println(0 + "\n" + 0);
            return;
        }
        time++;
        int[] dr = {-1,0,1,0};
        int[] dc = {0,1,0,-1};
        while(true){
            boolean[][] visited = new boolean[r][c];
            Deque<Pos> deque = new ArrayDeque<>();
            deque.add(new Pos(0,0));
            visited[0][0] = true;
            while(!deque.isEmpty()){
                Pos cur = deque.poll();
                for(int i=0;i<4;i++){
                    int nr = cur.r+dr[i];
                    int nc = cur.c+dc[i];
                    if(nr >= 0 && nr < r && nc >= 0 && nc < c && arr[nr][nc] == 0 && !visited[nr][nc]){
                        visited[nr][nc] = true;
                        deque.add(new Pos(nr,nc));
                    }
                }
            }
            int[][] temp = new int[r][c];
            for(int i=0;i<r;i++){
                temp = arr.clone();
            }
            int count = 0;
            for(int i=0;i<r;i++){
                for(int j=0;j<c;j++){
                    if(arr[i][j] == 1){
                        for(int k=0;k<4;k++){
                            int nr = i+dr[k];
                            int nc = j+dc[k];
                            if(nr >= 0 && nr < r && nc >= 0 && nc < c && arr[nr][nc] == 0 && visited[nr][nc]){
                                temp[i][j] = 0;
                                break;
                            }
                        }
                        if(temp[i][j] != 0){
                            count++;
                        }
                    }
                }
            }
            if(count == 0){
                System.out.println(time + "\n" + prev);
                return;
            } else {
                time++;
                arr = temp;
                prev = count;
            }
        }
    }
}