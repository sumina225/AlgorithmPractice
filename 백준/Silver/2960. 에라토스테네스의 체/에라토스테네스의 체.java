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
        boolean[] arr = new boolean[n+1];

        int count = 0;
        for(int i = 2; i <= n; i++){
            if(arr[i] == false){
                for(int j = i; j <= n; j+=i){
                    if(arr[j]) continue;
                    arr[j] = true;
                    count++;
                    if(count == k) {
                        System.out.println(j);
                        return;
                    }
                }
            }
        }
    }
}