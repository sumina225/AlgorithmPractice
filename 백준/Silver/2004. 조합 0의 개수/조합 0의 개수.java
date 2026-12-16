import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int two = count(n, 2) - count(m, 2) - count(n - m, 2);
        int five = count(n, 5) - count(m, 5) - count(n - m, 5);

        System.out.println(Math.min(two, five));
    }

    static int count(int n, int num) {
        int result = 0;

        while (n >= num) {
            n /= num;
            result += n;
        }

        return result;
    }
}