import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int m = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());
        int[] dr = {1, 0, -1, 0};
        int[] dc = {0, -1, 0, 1};
        int dir = 0;
        int r = 0;
        int c = 0;
        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());
            String s = st.nextToken();
            int num = Integer.parseInt(st.nextToken());
            if(s.equals("MOVE")){
                r += num*dr[dir];
                c += num*dc[dir];
                if(r < 0 || r > m || c < 0 || c > m){
                    System.out.println(-1);
                    return;
                }
            } else {
                if(num == 0){
                    dir = (dir - 1 + 4) % 4;
                } else {
                    dir = (dir + 1) % 4;
                }
            }
        }
        System.out.println(r + " " + c);
    }
}