import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int p = Integer.parseInt(br.readLine());

        for (int tc = 0; tc < p; tc++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            int a = 1;
            int b = 1;
            int count = 0;

            while (true) {
                int next = (a + b) % m;
                a = b;
                b = next;
                count++;

                if (a == 1 && b == 1) {
                    break;
                }
            }

            sb.append(n).append(" ").append(count).append("\n");
        }

        System.out.print(sb);
    }
}