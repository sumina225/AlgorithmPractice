import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        Set<String> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            String s = br.readLine();
            int[] count = new int[26];

            for (int j = 0; j < s.length(); j++) {
                count[s.charAt(j) - 'a']++;
            }

            StringBuilder sb = new StringBuilder();

            for (int j = 0; j < 26; j++) {
                for (int k = 0; k < count[j]; k++) {
                    sb.append((char) (j + 'a'));
                }
            }

            set.add(sb.toString());
        }

        System.out.println(set.size());
    }
}