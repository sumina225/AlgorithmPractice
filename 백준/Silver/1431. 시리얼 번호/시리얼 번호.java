import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    static class Serial {
        String s;
        int sum;

        Serial(String s) {
            this.s = s;

            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);

                if (c >= '0' && c <= '9') {
                    sum += c - '0';
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        Serial[] arr = new Serial[n];

        for (int i = 0; i < n; i++) {
            arr[i] = new Serial(br.readLine());
        }

        Arrays.sort(arr, (a, b) -> {
            if (a.s.length() != b.s.length()) {
                return a.s.length() - b.s.length();
            }

            if (a.sum != b.sum) {
                return a.sum - b.sum;
            }

            return a.s.compareTo(b.s);
        });

        StringBuilder sb = new StringBuilder();

        for (Serial serial : arr) {
            sb.append(serial.s).append("\n");
        }

        System.out.print(sb);
    }
}