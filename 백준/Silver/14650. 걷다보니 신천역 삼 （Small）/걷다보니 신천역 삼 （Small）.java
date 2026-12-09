import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static int count = 0;
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        func();
        System.out.println(count);
    }

    static void func(){
        if(sb.length() == n){
            int num = Integer.parseInt(sb.toString());
            if(num != 0 && num % 3 == 0){
                count++;
            }
            return;
        }
        for(int i = 0; i <= 2; i++){
            if(sb.length() == 0 && i == 0) continue;
            sb.append(i);
            func();
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}