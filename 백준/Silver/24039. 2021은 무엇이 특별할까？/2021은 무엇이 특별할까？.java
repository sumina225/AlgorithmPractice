import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int prev = 2;
        int num = 3;
        cute : while(true){
            for(int i = 2; i < num;i++){
                if(num % i == 0){
                    num++;
                    continue cute;
                }
            }
            if(num * prev > n){
                System.out.println(num*prev);
                return;
            }
            prev = num;
            num++;
        }
    }
}