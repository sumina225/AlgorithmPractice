import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        if (n == 0) {
            System.out.println(0);
            return;
        }

        while (n != 0) {
            int remain = n % -2;
            n /= -2;

            if (remain < 0) {
                remain += 2;
                n++;
            }

            sb.append(remain);
        }

        System.out.println(sb.reverse());
    }
}