import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int total = (1 << 10) - 1;
        if (n >= total) {
            System.out.println(-1);
            return;
        }

        long[] numbers = new long[total];
        int size = 0;

        for (int digit = 0; digit <= 9; digit++) {
            numbers[size++] = digit;
        }

        for (int index = 0; size <= n; index++) {
            long current = numbers[index];
            int lastDigit = (int) (current % 10);

            for (int digit = 0; digit < lastDigit; digit++) {
                numbers[size++] = current * 10 + digit;
            }
        }

        System.out.println(numbers[n]);
    }
}