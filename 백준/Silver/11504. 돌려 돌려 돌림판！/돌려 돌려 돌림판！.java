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
        for(int tc = 1; tc <= t; tc++){
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            StringBuilder sx = new StringBuilder();
            StringBuilder sy = new StringBuilder();
            for(int i = 0; i < 2; i++){
                st = new StringTokenizer(br.readLine());
                for(int j = 0; j < m; j++){
                    if(i == 0){
                        sx.append(st.nextToken());
                    } else {
                        sy.append(st.nextToken());
                    }
                }
            }
            int x = Integer.parseInt(sx.toString());
            int y = Integer.parseInt(sy.toString());
            st = new StringTokenizer(br.readLine());
            int[] arr = new int[n];
            for(int i = 0; i < n; i++){
                arr[i] = Integer.parseInt(st.nextToken());
            }
            int ans = 0;
            for(int i = 0; i < n; i++){
                int num = 0;
                StringBuilder temp = new StringBuilder();
                while(num < m){
                    temp.append(arr[(i+num)%n]);
                    num++;
                }
                int tempNum = Integer.parseInt(temp.toString());
                if(tempNum >= x && tempNum <= y){
                    ans++;
                }
            }
            sb.append(ans).append("\n");
        }
        System.out.println(sb);
    }
}
