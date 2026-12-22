import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();

        for (int i = 1; i <= 3 && i <= s.length(); i++) {
            int start = Integer.parseInt(s.substring(0, i));
            int num = start;
            int index = 0;

            while (index < s.length() && num <= 999) {
                String str = String.valueOf(num);

                if (!s.startsWith(str, index)) {
                    break;
                }

                index += str.length();
                num++;
            }

            if (index == s.length()) {
                System.out.println(start + " " + (num - 1));
                return;
            }
        }
    }
}