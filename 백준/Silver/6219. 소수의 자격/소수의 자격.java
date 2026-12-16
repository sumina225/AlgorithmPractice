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
        int d = Integer.parseInt(st.nextToken());
        boolean[] arr = new boolean[b+1];
        for (int i = 2; i*i <= b; i++) {
            if(!arr[i]){
                for(int j = i*i; j <= b; j+=i){
                    arr[j] = true;
                }
            }
        }
        int count = 0;
        for(int i = a; i <= b; i++) {
            if(!arr[i]){
                int num = i;
                while(num != 0){
                    if(num % 10 == d){
                        count++;
                        break;
                    }
                    num /= 10;
                }
            }
        }
        System.out.println(count);
    }
}