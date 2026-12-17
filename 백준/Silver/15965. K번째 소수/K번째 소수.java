import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        boolean[] arr = new boolean[10000000];
        int count = 0;
        int num = 2;
        while(count < n){
            if(!arr[num]){
                count++;
                if(count == n){
                    System.out.println(num);
                    return;
                }
                for(int i = num*2; i < 10000000; i+=num){
                    if(!arr[i]){
                        arr[i] = true;
                    }
                }
            }
            num++;
        }
    }
}