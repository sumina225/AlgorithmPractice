import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[n];
        arr[0] = Integer.parseInt(st.nextToken());
        for (int i = 1; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            int a = arr[0];
            int b = arr[i];
            while(b != 0){
                int temp = a % b;
                a = b;
                b = temp;
            }
            sb.append(arr[0] / a).append("/").append(arr[i] / a).append("\n");
        }
        System.out.println(sb);
    }
}