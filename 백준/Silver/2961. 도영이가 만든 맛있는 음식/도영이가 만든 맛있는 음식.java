import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static int[][] arr;
    static int min = Integer.MAX_VALUE;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        arr = new int[n][2];
        StringTokenizer st;
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
        }
        func(0,1,0);
        System.out.println(min);
    }

    static void func(int start, int sour, int bit){
        if(sour != 1 || bit != 0){
            min = Math.min(min, Math.abs(sour - bit));
        }
        if(start == n){
            return;
        }
        for(int i = start; i < n; i++){
            func(i+1, sour * arr[i][0], bit + arr[i][1]);
        }
    }
}