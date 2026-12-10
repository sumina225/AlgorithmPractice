import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int[] count = new int[10];
    static StringBuilder answer = new StringBuilder();
    static String b;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        String a = st.nextToken();
        b = st.nextToken();

        if (a.length() > b.length()) {
            System.out.println(-1);
            return;
        }

        for (int i = 0; i < a.length(); i++) {
            count[a.charAt(i) - '0']++;
        }

        if (a.length() < b.length()) {
            appendRemaining();
            System.out.println(answer);
            return;
        }

        if (find(0)) {
            System.out.println(answer);
        } else {
            System.out.println(-1);
        }
    }

    // 지금까지 고른 숫자가 B의 같은 길이 앞부분과 일치하는 상태
    static boolean find(int depth) {
        if (depth == b.length()) {
            return false; // 완성한 수가 B와 같음
        }

        int limit = b.charAt(depth) - '0';

        for (int digit = limit; digit >= 0; digit--) {
            if (count[digit] == 0 || (depth == 0 && digit == 0)) {
                continue;
            }

            count[digit]--;
            answer.append(digit);

            if (digit < limit) {
                appendRemaining();
                return true;
            }

            if (find(depth + 1)) {
                return true;
            }

            answer.setLength(answer.length() - 1);
            count[digit]++;
        }

        return false;
    }

    static void appendRemaining() {
        for (int digit = 9; digit >= 0; digit--) {
            for (int i = 0; i < count[digit]; i++) {
                answer.append(digit);
            }
        }
    }
}