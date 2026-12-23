import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();

        int[] arr = new int[26];

        for (int i = 0; i < s.length(); i++) {
            arr[s.charAt(i) - 'A']++;
        }

        int odd = 0;
        char[] ans = new char[s.length()];
        int left = 0;
        int right = s.length() - 1;

        for (int i = 0; i < 26; i++) {
            if (arr[i] % 2 == 1) {
                odd++;

                if (odd > 1) {
                    System.out.println("I'm Sorry Hansoo");
                    return;
                }

                ans[s.length() / 2] = (char) ('A' + i);
            }

            for (int j = 0; j < arr[i] / 2; j++) {
                ans[left++] = (char) ('A' + i);
                ans[right--] = (char) ('A' + i);
            }
        }

        System.out.println(new String(ans));
    }
}