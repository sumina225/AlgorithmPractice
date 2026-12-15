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
        boolean[] arr = new boolean[100001];
        List<Integer> list = new ArrayList<>();
        for(int i = 2; i < 100001; i++){
            if(!arr[i]){
                list.add(i);
                for(int j = i*2; j < 100001; j+=i){
                    arr[j] = true;
                }
            }
        }
        for (int tc = 0; tc < t; tc++) {
            int n = Integer.parseInt(br.readLine());

            for (int prime : list) {
                if (prime * prime > n) {
                    break;
                }

                int count = 0;
                while (n % prime == 0) {
                    n /= prime;
                    count++;
                }

                if (count > 0) {
                    sb.append(prime).append(' ').append(count).append('\n');
                }
            }

            if (n > 1) {
                sb.append(n).append(' ').append(1).append('\n');
            }
        }

        System.out.print(sb);
    }
}