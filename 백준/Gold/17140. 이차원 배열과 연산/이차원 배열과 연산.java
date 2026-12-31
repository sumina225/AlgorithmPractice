import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int r = Integer.parseInt(st.nextToken()) - 1;
        int c = Integer.parseInt(st.nextToken()) - 1;
        int k = Integer.parseInt(st.nextToken());

        int[][] arr = new int[100][100];
        int row = 3;
        int col = 3;

        for (int i = 0; i < 3; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < 3; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        for (int time = 0; time <= 100; time++) {
            if (arr[r][c] == k) {
                System.out.println(time);
                return;
            }

            if (time == 100) break;

            boolean isR = row >= col;

            int outer = isR ? row : col;
            int inner = isR ? col : row;

            int[][] next = new int[100][100];
            int max = 0;

            for (int i = 0; i < outer; i++) {
                int[] count = new int[101];

                // 숫자별 등장 횟수 계산
                for (int j = 0; j < inner; j++) {
                    int num = isR ? arr[i][j] : arr[j][i];

                    if (num != 0) {
                        count[num]++;
                    }
                }

                List<int[]> list = new ArrayList<>();

                for (int j = 1; j <= 100; j++) {
                    if (count[j] > 0) {
                        list.add(new int[]{j, count[j]});
                    }
                }

                // 등장 횟수 → 숫자 순서로 정렬
                list.sort((a, b) -> {
                    if (a[1] == b[1]) {
                        return Integer.compare(a[0], b[0]);
                    }
                    return Integer.compare(a[1], b[1]);
                });

                int idx = 0;

                for (int[] pair : list) {
                    if (idx >= 100) break;

                    if (isR) {
                        next[i][idx++] = pair[0];
                        next[i][idx++] = pair[1];
                    } else {
                        next[idx++][i] = pair[0];
                        next[idx++][i] = pair[1];
                    }
                }

                max = Math.max(max, idx);
            }

            if (isR) {
                col = max;
            } else {
                row = max;
            }

            arr = next;
        }

        System.out.println(-1);
    }
}