import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        int sum = k*(k+1)/2;
        if(sum > n) {
            System.out.println(-1);
        } else {
            int result = k-1 + ((n-sum) % k == 0 ? 0 : 1);
            System.out.println(result);
        }
    }
}