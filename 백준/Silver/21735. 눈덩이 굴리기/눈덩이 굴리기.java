import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static int m;
    static int[] arr;
    static int max = Integer.MIN_VALUE;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        arr = new int[n];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        func(0, 1, -1);
        System.out.println(max);
    }

    public static void func(int depth, int sum, int idx) {
        if(depth == m){
            max = Math.max(max, sum);
            return;
        }
        if(idx == n-1){
            max = Math.max(max, sum);
            return;
        }
        if(idx + 1 < n){
            func(depth+1, sum + arr[idx+1], idx+1);
        }
        if(idx + 2 < n){
            func(depth+1, sum / 2 + arr[idx+2], idx+2);
        }
    }
}