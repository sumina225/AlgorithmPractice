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

        char[][] map = new char[n][m];
        boolean[][] visited = new boolean[n][m];

        for(int i = 0; i < n; i++){
            map[i] = br.readLine().toCharArray();
        }

        StringBuilder sb = new StringBuilder();
        int count = 0;

        for(int i = 1; i < n - 1; i++){
            for(int j = 1; j < m - 1; j++){
                if(map[i][j] != '*') continue;

                int size = 0;

                while(true){
                    int k = size + 1;

                    if(i - k < 0 || i + k >= n ||
                            j - k < 0 || j + k >= m){
                        break;
                    }

                    if(map[i-k][j] != '*' ||
                            map[i+k][j] != '*' ||
                            map[i][j-k] != '*' ||
                            map[i][j+k] != '*'){
                        break;
                    }

                    visited[i-k][j] = true;
                    visited[i+k][j] = true;
                    visited[i][j-k] = true;
                    visited[i][j+k] = true;

                    size++;
                }

                if(size > 0){
                    visited[i][j] = true;
                    count++;

                    sb.append(i + 1).append(" ")
                            .append(j + 1).append(" ")
                            .append(size).append("\n");
                }
            }
        }

        // 모든 별이 십자가에 포함되는지 확인
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(map[i][j] == '*' && !visited[i][j]){
                    System.out.println(-1);
                    return;
                }
            }
        }

        System.out.println(count);
        System.out.print(sb);
    }
}