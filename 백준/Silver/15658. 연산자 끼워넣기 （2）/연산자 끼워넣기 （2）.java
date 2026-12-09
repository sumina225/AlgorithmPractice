import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static int[] arr;
    static int[] cal;
    static int max = Integer.MIN_VALUE;
    static int min = Integer.MAX_VALUE;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        arr = new int[n];
        cal = new int[4];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < 4; i++) {
            cal[i] = Integer.parseInt(st.nextToken());
        }
        func(1, arr[0]);
        System.out.println(max + "\n" + min);
    }

    static void func(int count, int ans) {
        if(count == n){
            max = Math.max(max, ans);
            min = Math.min(min, ans);
            return;
        }
        if(cal[0] != 0){
            cal[0]--;
            func(count+1, ans+arr[count]);
            cal[0]++;
        }
        if(cal[1] != 0){
            cal[1]--;
            func(count+1, ans-arr[count]);
            cal[1]++;
        }
        if(cal[2] != 0){
            cal[2]--;
            func(count+1, ans*arr[count]);
            cal[2]++;
        }
        if(cal[3] != 0){
            cal[3]--;
            func(count+1, ans/arr[count]);
            cal[3]++;
        }
    }
}