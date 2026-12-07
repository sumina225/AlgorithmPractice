import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int[] factorial = new int[11];
        factorial[0] = 1;
        for (int i = 1; i <= 10; i++) {
            factorial[i] = factorial[i - 1] * i;
        }

        String line;
        while ((line = br.readLine()) != null) {
            StringTokenizer st = new StringTokenizer(line);
            String a = st.nextToken();
            int b = Integer.parseInt(st.nextToken());

            StringBuilder output = new StringBuilder();
            output.append(a).append(' ').append(b).append(" = ");

            if (b > factorial[a.length()]) {
                output.append("No permutation");
            } else {
                StringBuilder remaining = new StringBuilder(a);
                int rank = b - 1;

                while (remaining.length() > 0) {
                    int blockSize = factorial[remaining.length() - 1];
                    int index = rank / blockSize;

                    output.append(remaining.charAt(index));
                    remaining.deleteCharAt(index);
                    rank %= blockSize;
                }
            }

            System.out.println(output);
        }
    }
}