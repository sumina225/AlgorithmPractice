import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        Integer[] arr = new Integer[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }
        Arrays.sort(arr, (a, b) -> b - a);
        long sum = 0;
        for(int i = 1; i <= n; i++) {
            int num = arr[i-1] - i + 1;
            if(num > 0) {
                sum += num;
            }
        }
        System.out.println(sum);
    }
}