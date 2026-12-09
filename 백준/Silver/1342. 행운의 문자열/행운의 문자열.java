import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    static char[] chars;
    static int n;
    static int fullMask;
    static int[][] memo;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        chars = br.readLine().toCharArray();
        Arrays.sort(chars);

        n = chars.length;
        fullMask = (1 << n) - 1;
        memo = new int[1 << n][n + 1];

        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }

        System.out.println(dfs(0, n)); // n은 아직 고른 문자가 없다는 뜻
    }

    static int dfs(int usedMask, int last) {
        if (usedMask == fullMask) {
            return 1;
        }
        if (memo[usedMask][last] != -1) {
            return memo[usedMask][last];
        }

        int count = 0;
        char prev = '.';

        for (int i = 0; i < n; i++) {
            int bit = 1 << i;
            char current = chars[i];

            if ((usedMask & bit) != 0 || current == prev) {
                continue;
            }
            if (last != n && chars[last] == current) {
                continue;
            }

            count += dfs(usedMask | bit, i);
            prev = current;
        }

        return memo[usedMask][last] = count;
    }
}