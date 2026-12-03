import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int m = Integer.parseInt(br.readLine());
        boolean[] arr = new boolean[n-1];
        if(m == 0){
            System.out.println(n);
            return;
        }
        for(int i = 0; i < m; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken()) - 1;
            int b = Integer.parseInt(st.nextToken()) - 1;
            for(int j = a; j < b; j++){
                arr[j] = true;
            }
        }
        int count = 1;
        for(int i = 0; i < n-1; i++){
            if(!arr[i]){
                count++;
            }
        }
        System.out.println(count);
    }
}