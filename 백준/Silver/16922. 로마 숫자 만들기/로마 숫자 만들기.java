import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        boolean[] visited = new boolean[50 * n + 1];
        int ans = 0;

        for(int i = 0; i <= n; i++){
            for(int j = 0; j <= n - i; j++){
                for(int k = 0; k <= n - i - j; k++){
                    int l = n - i - j - k;

                    int sum = i + 5 * j + 10 * k + 50 * l;

                    if(!visited[sum]){
                        visited[sum] = true;
                        ans++;
                    }
                }
            }
        }

        System.out.println(ans);
    }
}