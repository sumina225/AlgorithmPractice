import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        for(int tc = 0; tc < t; tc++){
            int n = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            int sum = 0;

            for(int i = 0; i < 6; i++){
                sum += Integer.parseInt(st.nextToken());
            }

            int ans = 1;

            while(sum <= n){
                sum *= 4;
                ans++;
            }

            sb.append(ans).append("\n");
        }

        System.out.print(sb);
    }
}