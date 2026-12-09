import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int[] arr;
    static int[] used = new int[4];
    static int[][][][][] memo;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        arr = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < 4; i++) {
            used[i] = Integer.parseInt(st.nextToken());
        }

        memo = new int[used[0] + 1][used[1] + 1][used[2] + 1][used[3] + 1][];
        memo[0][0][0][0] = new int[]{arr[0], arr[0]};

        int[] result = solve(n - 1);
        System.out.println(result[1] + "\n" + result[0]);
    }

    static int[] solve(int lastIndex) {
        int[] cached = memo[used[0]][used[1]][used[2]][used[3]];
        if (cached != null) {
            return cached;
        }

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int op = 0; op < 4; op++) {
            if (used[op] == 0) {
                continue;
            }

            used[op]--;
            int[] prev = solve(lastIndex - 1);
            used[op]++;

            min = Math.min(min, calculate(prev[0], arr[lastIndex], op));
            max = Math.max(max, calculate(prev[1], arr[lastIndex], op));
        }

        int[] result = {min, max};
        memo[used[0]][used[1]][used[2]][used[3]] = result;
        return result;
    }

    static int calculate(int left, int right, int op) {
        switch (op) {
            case 0:
                return left + right;
            case 1:
                return left - right;
            case 2:
                return left * right;
            default:
                return left / right;
        }
    }
}