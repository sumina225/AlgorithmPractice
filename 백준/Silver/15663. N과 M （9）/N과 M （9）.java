import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static int m;
    static int[] arr;
    static StringBuilder sb = new StringBuilder();
    static Set<String> set = new HashSet<>();
    static boolean[] visited;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        arr = new int[n];
        visited = new boolean[n];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(arr);
        dfs(new int[m], 0);
        System.out.println(sb);
    }

    public static void dfs(int[] a, int depth) {
        if(depth == m) {
            StringBuilder temp = new StringBuilder();
            for(int i = 0; i < m; i++) {
                temp.append(a[i]).append(" ");
            }
            if(set.contains(temp.toString())) return;
            set.add(temp.toString());
            sb.append(temp).append("\n");
            return;
        }
        for(int i = 0; i < n; i++) {
            if(!visited[i]) {
                visited[i] = true;
                a[depth] = arr[i];
                dfs(a, depth + 1);
                visited[i] = false;
            }
        }
    }
}