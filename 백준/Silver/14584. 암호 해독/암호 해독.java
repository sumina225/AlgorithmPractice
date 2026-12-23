import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String s = br.readLine();
        int n = Integer.parseInt(br.readLine());

        String[] arr = new String[n];

        for (int i = 0; i < n; i++) {
            arr[i] = br.readLine();
        }

        for (int i = 0; i < 26; i++) {
            StringBuilder sb = new StringBuilder();

            for (int j = 0; j < s.length(); j++) {
                char c = (char) ((s.charAt(j) - 'a' + i) % 26 + 'a');
                sb.append(c);
            }

            String result = sb.toString();

            for (int j = 0; j < n; j++) {
                if (result.contains(arr[j])) {
                    System.out.println(result);
                    return;
                }
            }
        }
    }
}