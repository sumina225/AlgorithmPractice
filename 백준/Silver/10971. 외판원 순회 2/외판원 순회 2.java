import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static int m;
    static int[][] arr;
    static boolean[] visited;
    static int min = Integer.MAX_VALUE;
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        arr = new int[n][n];
        visited = new boolean[n];
        StringTokenizer st;
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < n; j++){
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        for(int i = 0; i < n; i++){
            visited[i] = true;
            func(i, i, 0, 0);
            visited[i] = false;
        }
        System.out.println(min);
    }

    static void func(int start, int index, int depth, int sum){
        if(depth == n-1) {
            if(arr[index][start] == 0){
                return;
            }
            min = Math.min(min, sum + arr[index][start]);
            return;
        }
        if(sum > min){
            return;
        }
        for(int i = 0; i < n; i++){
            if(!visited[i] && arr[index][i] != 0){
                visited[i] = true;
                func(start, i, depth+1, sum+arr[index][i]);
                visited[i] = false;
            }
        }
    }
}