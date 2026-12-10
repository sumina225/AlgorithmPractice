import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    static List<Integer>[] lists;
    static boolean[] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        lists = new ArrayList[n];
        visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            lists[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            lists[a].add(b);
            lists[b].add(a);
        }

        for (int i = 0; i < n; i++) {
            visited[i] = true;

            if (func(1, i)) {
                System.out.println(1);
                return;
            }

            visited[i] = false;
        }

        System.out.println(0);
    }

    static boolean func(int count, int idx) {
        if (count == 5) {
            return true;
        }

        for (int next : lists[idx]) {
            if (visited[next]) {
                continue;
            }

            visited[next] = true;

            if (func(count + 1, next)) {
                return true;
            }

            visited[next] = false;
        }

        return false;
    }
}