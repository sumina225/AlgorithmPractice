import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[] count = new int[100001];

        for(int i = 0; i < n; i++) {
            int tip = Integer.parseInt(br.readLine());
            count[tip]++;
        }

        long sum = 0;
        int rank = 0;

        for(int i = 100000; i >= 1; i--) {
            for(int j = 0; j < count[i]; j++) {
                int tip = i - rank;

                if(tip <= 0) {
                    System.out.println(sum);
                    return;
                }

                sum += tip;
                rank++;
            }
        }

        System.out.println(sum);
    }
}