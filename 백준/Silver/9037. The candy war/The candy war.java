import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        int t = Integer.parseInt(br.readLine());
        for(int tc=0; tc<t; tc++){
            int n = Integer.parseInt(br.readLine());
            int[] arr = new int[n];
            st = new StringTokenizer(br.readLine());
            for(int i=0; i<n; i++){
                arr[i] = Integer.parseInt(st.nextToken());
                arr[i] = arr[i] % 2 == 0 ? arr[i] : arr[i] + 1;
            }
            int count = 0;
            while(true) {
                int num = arr[0];
                boolean flag = true;
                for(int i = 1; i < n; i++) {
                    if(num != arr[i]){
                        flag = false;
                    }
                }
                if(flag){
                    sb.append(count).append("\n");
                    break;
                }
                int[] temp = new int[n];
                for(int i=0; i<n; i++){
                    temp[i] = arr[i]/2 + arr[(i-1 + n) % n] / 2;
                    temp[i] = temp[i] % 2 == 0 ? temp[i] : temp[i] + 1;
                }
                arr = temp;
                count++;
            }
        }
        System.out.println(sb);
    }
}
