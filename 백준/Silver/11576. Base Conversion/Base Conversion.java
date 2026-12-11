import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(br.readLine());
        int sum = 0;
        st = new StringTokenizer(br.readLine());
        for(int i = m - 1; i >= 0; i--){
            int num = Integer.parseInt(st.nextToken());
            sum += num*Math.pow(a, i);
        }
        StringBuilder sb = new StringBuilder();
        while(sum > 0){
            sb.insert(0, sum % b + " ");
            sum /= b;
        }
        System.out.println(sb.toString().trim());
    }
}