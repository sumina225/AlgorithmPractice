import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        boolean[] arr = new boolean[n+1];
        long sum = 0;
        for(int i=1;i<=n;i++){
            for(int j=i;j<=n;j+=i){
                sum += i;
            }

        }
        System.out.println(sum);
    }
}