import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        for(int tc = 0; tc < t; tc++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int[] arr = new int[n];
            for(int i = 0; i < n; i++){
                arr[i] = Integer.parseInt(st.nextToken());
            }
            long sum = 0;
            for(int i = 0; i < n; i++){
                for(int j = i+1; j < n; j++){
                    int a = arr[i];
                    int b = arr[j];
                    while(b != 0){
                        int temp = a % b;
                        a = b;
                        b = temp;
                    }
                    sum += a;
                }
            }
            sb.append(sum).append("\n");
        }
        System.out.println(sb);
    }
}