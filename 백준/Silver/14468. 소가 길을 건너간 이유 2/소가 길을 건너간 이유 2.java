import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();

        Set<Character> set = new HashSet<>();
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (set.contains(c)) continue;
            set.add(c);

            Set<Character> set1 = new HashSet<>();

            for (int j = i + 1; j < s.length(); j++) {
                char next = s.charAt(j);

                if (next == c) {
                    count += set1.size();
                    break;
                }

                if (set.contains(next)) continue;

                if (set1.contains(next)) {
                    set1.remove(next);
                } else {
                    set1.add(next);
                }
            }
        }

        System.out.println(count);
    }
}