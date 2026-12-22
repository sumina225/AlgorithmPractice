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
            set.add(minRotation(br.readLine()));
        }

        System.out.println(set.size());
    }

    static String minRotation(String s) {
        int len = s.length();
        String str = s + s;
        int i = 0;
        int j = 1;
        int k = 0;

        while (i < len && j < len && k < len) {
            if (str.charAt(i + k) == str.charAt(j + k)) {
                k++;
            } else {
                if (str.charAt(i + k) > str.charAt(j + k)) {
                    i += k + 1;
                } else {
                    j += k + 1;
                }

                if (i == j) j++;
                k = 0;
            }
        }

        int start = Math.min(i, j);
        return str.substring(start, start + len);
    }
}