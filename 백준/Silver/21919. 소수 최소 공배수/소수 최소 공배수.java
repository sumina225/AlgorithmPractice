import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[] arr = new int[n];
        int max = 0;

        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            max = Math.max(max, arr[i]);
        }

        boolean[] visited = new boolean[max + 1];

        for (int i = 2; i * i <= max; i++) {
            if (visited[i]) continue;

            for (int j = i * i; j <= max; j += i) {
                visited[j] = true;
            }
        }

        long result = 1;

        for (int i = 0; i < n; i++) {
            if (!visited[arr[i]]) {
                result *= arr[i];
                visited[arr[i]] = true;
            }
        }

        System.out.println(result == 1 ? -1 : result);
    }
}