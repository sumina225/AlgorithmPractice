import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    static int n, k;
    static int[] x, y, selected;
    static int answer = Integer.MAX_VALUE;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());

        x = new int[n];
        y = new int[n];
        selected = new int[k];

        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());
            x[i] = Integer.parseInt(st.nextToken());
            y[i] = Integer.parseInt(st.nextToken());
        }

        dfs(0, 0);

        System.out.println(answer);
    }

    static void dfs(int start, int depth){
        if(depth == k){
            check();
            return;
        }

        for(int i = start; i < n; i++){
            selected[depth] = i;
            dfs(i + 1, depth + 1);
        }
    }

    static void check(){
        int max = 0;

        for(int i = 0; i < n; i++){
            int min = Integer.MAX_VALUE;

            for(int j = 0; j < k; j++){
                int idx = selected[j];

                int dist = Math.abs(x[i] - x[idx])
                        + Math.abs(y[i] - y[idx]);

                min = Math.min(min, dist);
            }

            max = Math.max(max, min);

            if(max >= answer) return;
        }

        answer = Math.min(answer, max);
    }
}