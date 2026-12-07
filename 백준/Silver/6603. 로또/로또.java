import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static final int PICK = 6;
    static int n;
    static int[] arr;
    static int[] selected = new int[PICK];
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        boolean first = true;

        while (true) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            n = Integer.parseInt(st.nextToken());

            if (n == 0) {
                break;
            }

            arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }

            if (!first) {
                sb.append('\n');
            }
            first = false;

            dfs(0, 0);
            System.out.print(sb);
            sb.setLength(0);
        }
    }

    static void dfs(int depth, int index) {
        if (depth == PICK) {
            sb.append(selected[0]);
            for (int i = 1; i < PICK; i++) {
                sb.append(' ').append(selected[i]);
            }
            sb.append('\n');
            return;
        }

        int needed = PICK - depth;

        for (int i = index; i <= n - needed; i++) {
            selected[depth] = arr[i];
            dfs(depth + 1, i + 1);
        }
    }
}