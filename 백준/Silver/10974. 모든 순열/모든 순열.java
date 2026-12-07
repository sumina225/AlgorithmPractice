import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static int n;
    static StringBuilder sb = new StringBuilder();
    static boolean[] visited;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        visited = new boolean[n + 1];
        dfs(0, new ArrayList<>());
        System.out.println(sb);
    }

    static void dfs(int depth, List<Integer> path) {
        if(depth == n) {
            for(int i = 0; i < n; i++) {
                sb.append(path.get(i)).append(" ");
            }
            sb.append("\n");
            return;
        }
        for(int i = 1; i <= n; i++) {
            if(!visited[i]) {
                visited[i] = true;
                path.add(i);
                dfs(depth + 1, path);
                path.remove(path.size() - 1);
                visited[i] = false;
            }
        }
    }
}