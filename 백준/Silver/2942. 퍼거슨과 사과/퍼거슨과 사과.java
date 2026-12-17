import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();

        int r = Integer.parseInt(st.nextToken());
        int g = Integer.parseInt(st.nextToken());

        int num = gcd(r, g);

        for (int i = 1; i * i <= num; i++) {
            if (num % i == 0) {
                sb.append(i).append(" ")
                        .append(r / i).append(" ")
                        .append(g / i).append("\n");

                int j = num / i;

                if (i != j) {
                    sb.append(j).append(" ")
                            .append(r / j).append(" ")
                            .append(g / j).append("\n");
                }
            }
        }

        System.out.print(sb);
    }

    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}