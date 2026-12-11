import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static char[][] arr;
    static boolean flag = false;
    static class Pos{
        int row, col;
        Pos(int row, int col){
            this.row = row;
            this.col = col;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        arr = new char[n][n];

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for(int j = 0; j < n; j++) {
                arr[i][j] = st.nextToken().charAt(0);
            }
        }

        func(0, new Pos[3], 0, 0);
        if(flag) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    static void func(int count, Pos[] poss, int row, int col) {
        if(count == 3){
            func2(poss);
            return;
        }

        for(int i = row; i < n; i++) {
            for(int j = (i == row ? col : 0); j < n; j++) {
                if(arr[i][j] == 'X' && !flag){
                    poss[count] = new Pos(i, j);
                    func(count + 1, poss, i, j + 1);
                }
            }
        }
    }

    static void func2(Pos[] poss){
        char[][] temp = new char[n][n];
        for(int i = 0; i < n; i++) {
            temp[i] = arr[i].clone();
        }
        for(int i = 0; i < 3; i++) {
            temp[poss[i].row][poss[i].col] = 'O';
        }
        int[] dr = {0, 0, 1, -1};
        int[] dc = {1, -1, 0, 0};
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(temp[i][j] == 'T') {
                    for(int k = 0; k < 4; k++) {
                        int count = 1;
                        while(true){
                            int nr = i + dr[k]*count;
                            int nc = j + dc[k]*count;
                            if(nr < 0 || nr >= n || nc < 0 || nc >= n || temp[nr][nc] == 'O') {
                                break;
                            }
                            if(temp[nr][nc] == 'S') {
                                return;
                            }
                            count++;
                        }
                    }
                }
            }
        }
        flag = true;
    }
}