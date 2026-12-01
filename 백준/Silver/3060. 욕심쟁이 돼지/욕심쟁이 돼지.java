import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        for(int tc = 0; tc < t; tc++){
            int n = Integer.parseInt(br.readLine());
            int[] arr = new int[7];
            st = new StringTokenizer(br.readLine());
            int sum = 0;
            for(int i = 1; i < 7; i++){
                arr[i] = Integer.parseInt(st.nextToken());
                sum += arr[i];
            }
            int ans = 1;
            while(n >= sum){
                int[] temp = new int[7];
                sum = 0;
                for(int i = 1; i < 7; i++){
                    temp[i] = arr[i] + arr[i + 1 == 7 ? 1 : i + 1] + arr[i - 1 == 0 ? 6 : i - 1] + arr[(i + 2) % 6 + 1];
                    sum += temp[i];
                }
                arr = temp;
                ans++;
            }
            sb.append(ans).append("\n");
        }
        System.out.println(sb);
    }
}
