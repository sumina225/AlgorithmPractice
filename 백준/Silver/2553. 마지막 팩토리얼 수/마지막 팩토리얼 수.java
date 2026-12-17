import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int two = 0;
        int five = 0;
        int result = 1;

        for (int i = 2; i <= n; i++) {
            int num = i;

            while (num % 2 == 0) {
                two++;
                num /= 2;
            }

            while (num % 5 == 0) {
                five++;
                num /= 5;
            }

            result = (result * num) % 10;
        }

        for (int i = 0; i < two - five; i++) {
            result = (result * 2) % 10;
        }

        System.out.println(result);
    }
}