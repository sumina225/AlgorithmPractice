import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        boolean[] visited = new boolean[n + 1];
        int count = 0;
        int max = 0;

        for (int i = 0; i < 2 * n; i++) {
            int a = Integer.parseInt(st.nextToken());

            if (visited[a]) {
                count--;
            } else {
                visited[a] = true;
                count++;
                max = Math.max(max, count);
            }
        }

        System.out.println(max);
    }
}