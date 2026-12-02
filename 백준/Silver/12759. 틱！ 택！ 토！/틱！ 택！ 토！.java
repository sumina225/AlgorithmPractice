import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int n = Integer.parseInt(br.readLine());
        int[][] arr = new int[3][3];
        int ans = 0;
        for(int i = 0; i < 9; i++){
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken())-1;
            int b = Integer.parseInt(st.nextToken())-1;
            arr[a][b] = n == 1 ? i%2 + 1 : (i+1)%2 + 1;
            if((arr[(a+1)%3][b] == arr[a][b] && arr[(a+2)%3][b] == arr[a][b]) || (arr[a][(b+1)%3] == arr[a][b] && arr[a][(b+2)%3] == arr[a][b])){
                System.out.println(arr[a][b]);
                return;
            }
            if((a+b) % 2 == 0){
                if(a == b){
                    if(arr[(a+1)%3][(b+1)%3] == arr[a][b] && arr[(a+2)%3][(b+2)%3] == arr[a][b]){
                        System.out.println(arr[a][b]);
                        return;
                    }
                }
                if(a != b || a == 1){
                    if(arr[(a-1+3)%3][(b+1)%3] == arr[a][b] && arr[(a-2+3)%3][(b+2)%3] == arr[a][b]){
                        System.out.println(arr[a][b]);
                        return;
                    }
                }
            }
        }
        System.out.println(0);
    }
}
