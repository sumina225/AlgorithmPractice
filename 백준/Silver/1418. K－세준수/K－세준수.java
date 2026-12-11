import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int K = Integer.parseInt(br.readLine());

        int[] maxp = new int[N + 1];
        for (int i = 2; i <= N; i++) {
            if (maxp[i] == 0) {
                for (int j = i; j <= N; j += i) {
                    maxp[j] = i;
                }
            }
        }

        int cnt = 0;
        for (int i = 1; i <= N; i++) {
            if (maxp[i] <= K) cnt++;
        }

        System.out.println(cnt);
    }
}