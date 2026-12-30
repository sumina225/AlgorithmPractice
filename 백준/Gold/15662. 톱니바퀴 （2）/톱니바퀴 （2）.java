import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        String[] board = new String[t];
        for (int i = 0; i < t; i++) {
            board[i] = br.readLine();
        }
        int k = Integer.parseInt(br.readLine());
        for(int i = 0; i < k; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken()) - 1;
            int y = Integer.parseInt(st.nextToken());
            String[] temp = board.clone();
            int dir = y;
            if(dir > 0){
                temp[x] = board[x].charAt(7) + board[x].substring(0, 7);
            } else {
                temp[x] = board[x].substring(1) + board[x].charAt(0);
            }
            dir = -dir;
            for(int j = x + 1; j < t; j++){
                if(board[j-1].charAt(2) != board[j].charAt(6)){
                    if(dir > 0){
                        temp[j] = board[j].charAt(7) + board[j].substring(0, 7);
                        dir = -dir;
                    } else {
                        temp[j] = board[j].substring(1) + board[j].charAt(0);
                        dir = -dir;
                    }
                } else {
                    break;
                }
            }
            dir = -y;
            for(int j = x-1; j >= 0; j--){
                if(board[j+1].charAt(6) != board[j].charAt(2)){
                    if(dir > 0){
                        temp[j] = board[j].charAt(7) + board[j].substring(0, 7);
                        dir = -dir;
                    } else {
                        temp[j] = board[j].substring(1) + board[j].charAt(0);
                        dir = -dir;
                    }
                }else{
                    break;
                }
            }
            board = temp.clone();
        }
        int ans = 0;
        for(int i = 0; i < t; i++){
            if(board[i].charAt(0) == '1'){
                ans++;
            }
        }
        System.out.println(ans);
    }
}