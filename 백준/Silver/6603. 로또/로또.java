import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static int[] arr;
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        while(true) {
            st = new StringTokenizer(br.readLine());
            n = Integer.parseInt(st.nextToken());
            if(n == 0) break;
            arr = new int[n];
            for(int i = 0; i < n; i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }
            dfs(0, 0, new int[6]);
            sb.append("\n");
        }
        System.out.println(sb);
    }

    static void dfs(int depth, int index, int[] a) {
        if(depth == 6){
            for(int i = 0; i < 6; i++) {
                sb.append(a[i]).append(" ");
            }
            sb.append("\n");
            return;
        }
        for(int i = index; i < n; i++) {
            a[depth] = arr[i];
            dfs(depth + 1, i + 1, a);
        }
    }
}