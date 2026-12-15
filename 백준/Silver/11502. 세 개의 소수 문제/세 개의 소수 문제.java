import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int t = Integer.parseInt(br.readLine());
        int limit = 1000;
        boolean[] isComposite = new boolean[limit];

        for (int i = 2; i * i < limit; i++) {
            if (isComposite[i]) continue;

            for (int j = i * i; j < limit; j += i) {
                isComposite[j] = true;
            }
        }

        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i < limit; i++) {
            if (!isComposite[i]) {
                primes.add(i);
            }
        }

        for (int tc = 0; tc < t; tc++) {
            int k = Integer.parseInt(br.readLine());
            appendAnswer(k, primes, isComposite, sb);
        }

        System.out.print(sb);
    }

    static void appendAnswer(int k, List<Integer> primes,
                             boolean[] isComposite, StringBuilder sb) {
        for (int i = 0; i < primes.size(); i++) {
            int a = primes.get(i);

            for (int j = i; j < primes.size(); j++) {
                int b = primes.get(j);
                int c = k - a - b;

                if (c < b) break;

                if (!isComposite[c]) {
                    sb.append(a).append(' ')
                            .append(b).append(' ')
                            .append(c).append('\n');
                    return;
                }
            }
        }

        sb.append(0).append('\n');
    }
}