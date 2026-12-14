import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int t = Integer.parseInt(br.readLine());
        int[] students = new int[300];
        boolean[] seen = new boolean[1_000_000];

        for (int tc = 0; tc < t; tc++) {
            int g = Integer.parseInt(br.readLine());

            for (int i = 0; i < g; i++) {
                students[i] = Integer.parseInt(br.readLine());
            }

            for (int num = g; ; num++) {
                int checked = 0;

                while (checked < g) {
                    int remainder = students[checked] % num;

                    if (seen[remainder]) {
                        break;
                    }

                    seen[remainder] = true;
                    checked++;
                }

                // 이번 후보에서 true로 바꾼 칸만 되돌린다.
                for (int i = 0; i < checked; i++) {
                    seen[students[i] % num] = false;
                }

                if (checked == g) {
                    sb.append(num).append('\n');
                    break;
                }
            }
        }

        System.out.print(sb);
    }
}