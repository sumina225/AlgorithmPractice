import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int prev = 2;
        int num = 3;
        cute: while (true) {
            int limit = (int) Math.sqrt(num);

            for (int i = 2; i <= limit; i++) {
                if (num % i == 0) {
                    num += 2;       // 합성수면 다음 홀수로
                    continue cute;
                }
            }

            if (num * prev > n) {
                System.out.println(num * prev);
                return;
            }

            prev = num;
            num += 2;               // 소수여도 다음 후보는 홀수
        }
    }
}