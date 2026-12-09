import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int[] arr;
    static int count;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        arr = new int[10];
        for(int i=0;i<10;i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        func(0, 0, -1, -1);
        System.out.println(count);
    }

    static void func(int depth, int pnt, int prev, int prev2) {
        if(depth == 10){
            if(pnt >= 5) count++;
            return;
        }
        for(int i = 1; i <= 5; i++){
            if(i == prev && i == prev2) continue;
            if(i == arr[depth]){
                func(depth+1, pnt+1, i, prev);
            }else{
                func(depth+1, pnt, i, prev);
            }
        }
    }

}