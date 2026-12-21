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
        int m = Integer.parseInt(st.nextToken());
        int[] arr = new int[1000001];
        for (int i = 0; i < m; i++) {
            int num = Integer.parseInt(br.readLine());
            for(int j = 1; j <= num; j++) {
                arr[j] += j;
            }
        }
        int ans = 0;
        int max = 0;
        for(int i = 1; i < 1000001; i++) {
            if(arr[i] == 0) break;
            if(arr[i] > max){
                max = Math.min(arr[i], i*n);
                ans = i;
            }
        }
        System.out.println(ans + " " + max);

    }
}