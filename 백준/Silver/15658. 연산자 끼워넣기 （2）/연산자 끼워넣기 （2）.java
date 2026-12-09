import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int[] limit = new int[4];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < 4; i++) {
            limit[i] = Math.min(Integer.parseInt(st.nextToken()), n - 1);
        }

        int[][][][][] dp =
                new int[limit[0] + 1][limit[1] + 1][limit[2] + 1][limit[3] + 1][];
        dp[0][0][0][0] = new int[]{arr[0], arr[0]};

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int plus = 0; plus <= limit[0]; plus++) {
            for (int minus = 0; minus <= limit[1]; minus++) {
                for (int multiply = 0; multiply <= limit[2]; multiply++) {
                    for (int divide = 0; divide <= limit[3]; divide++) {
                        int[] current = dp[plus][minus][multiply][divide];
                        if (current == null) {
                            continue;
                        }

                        int next = plus + minus + multiply + divide + 1;
                        if (next == n) {
                            min = Math.min(min, current[0]);
                            max = Math.max(max, current[1]);
                            continue;
                        }

                        int[] used = {plus, minus, multiply, divide};

                        for (int op = 0; op < 4; op++) {
                            if (used[op] == limit[op]) {
                                continue;
                            }

                            int nextMin = calculate(current[0], arr[next], op);
                            int nextMax = calculate(current[1], arr[next], op);

                            used[op]++;
                            int[] target = dp[used[0]][used[1]][used[2]][used[3]];

                            if (target == null) {
                                dp[used[0]][used[1]][used[2]][used[3]] =
                                        new int[]{nextMin, nextMax};
                            } else {
                                target[0] = Math.min(target[0], nextMin);
                                target[1] = Math.max(target[1], nextMax);
                            }

                            used[op]--;
                        }
                    }
                }
            }
        }

        System.out.println(max + "\n" + min);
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