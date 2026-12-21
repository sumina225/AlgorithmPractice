import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        char[] arr = br.readLine().toCharArray();
        int n = arr.length;
        int count = 0;

        for (int i = 1; i <= n; i++) {
            if (arr[i - 1] == 'N') continue;

            count++;

            for (int j = i; j <= n; j += i) {
                if (arr[j - 1] == 'Y') {
                    arr[j - 1] = 'N';
                } else {
                    arr[j - 1] = 'Y';
                }
            }
        }

        System.out.println(count);
    }
}