import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[14];
        for(int i=0;i<14;i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        int count1 = 0;
        int count2 = 0;
        int money1 = n;
        int money2 = n;
        for(int i=0;i<14;i++) {
            if(arr[i] <= money1){
                count1 += money1 / arr[i];
                money1 %= arr[i];
            }
            if(i >= 3){
                if(arr[i] > arr[i-1] && arr[i-1] > arr[i-2] && arr[i-2] > arr[i-3]) {
                    money2 += arr[i]*count2;
                } else if(arr[i] < arr[i-1] && arr[i-1] < arr[i-2] && arr[i-2] < arr[i-3]){
                    count2 += money2 / arr[i];
                    money2 %= arr[i];
                }
            }
        }
        int ans1 = count1*arr[13] + money1;
        int ans2 = count2*arr[13] + money2;
        if(ans1 < ans2) {
            System.out.println("TIMING");
        } else if(ans1 == ans2) {
            System.out.println("SAMESAME");
        } else {
            System.out.println("BNP");
        }

    }
}
