import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[] count = new int[100001];
        int max = 0;
        int sum = 0;

        for(int i = 0; i < n; i++) {
            int price = Integer.parseInt(br.readLine());
            count[price]++;
            max = Math.max(max, price);
        }

        int rank = 0;

        for(int i = max; i >= 1; i--) {
            for(int j = 0; j < count[i]; j++) {
                rank++;

                if(rank % 3 == 0) continue;

                sum += i;
            }
        }

        System.out.println(sum);
    }
}