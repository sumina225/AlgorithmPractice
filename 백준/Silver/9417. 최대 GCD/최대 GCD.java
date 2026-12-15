import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for(int tc = 1; tc <= n; tc++){
            st = new StringTokenizer(br.readLine());
            int[] arr = new int[st.countTokens()];
            for(int i = 0; i < arr.length; i++){
                arr[i] = Integer.parseInt(st.nextToken());
            }
            int max = 0;
            for(int i = 0; i < arr.length; i++){
                for(int j = i+1; j < arr.length; j++){
                    int a = arr[i];
                    int b = arr[j];
                    while(b != 0){
                        int temp = a % b;
                        a = b;
                        b = temp;
                    }
                    max = Math.max(max, a);
                }
            }
            sb.append(max).append("\n");
        }
        System.out.print(sb);
    }
}