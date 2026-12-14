import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();

        int[] count = new int[10];
        int sum = 0;

        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            count[digit]++;
            sum += digit;
        }

        if (count[0] == 0 || sum % 3 != 0) {
            System.out.println(-1);
            return;
        }

        StringBuilder sb = new StringBuilder(s.length());

        for (int digit = 9; digit >= 0; digit--) {
            for (int i = 0; i < count[digit]; i++) {
                sb.append(digit);
            }
        }

        System.out.println(sb);
    }
}