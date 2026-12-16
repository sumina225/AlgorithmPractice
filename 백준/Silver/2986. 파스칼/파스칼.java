import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int counter = 0;

        for (int i = n - 1; i >= 1; i--) {
            counter++;

            if (n % i == 0) {
                break;
            }
        }

        System.out.println(counter);
    }
}