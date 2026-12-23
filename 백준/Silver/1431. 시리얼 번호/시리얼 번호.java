import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String[] arr = new String[n];
        for (int i = 0; i < n; i++) {
            arr[i] = br.readLine();
        }
        Arrays.sort(arr, (a, b) -> {
            if(a.length() != b.length()){
                return a.length() - b.length();
            }
            int aSum = 0;
            int bSum = 0;
            for(int i = 0; i < a.length(); i++){
                if(a.charAt(i) >= '0' && a.charAt(i) <= '9'){
                    aSum += a.charAt(i) - '0';
                }
                if(b.charAt(i) >= '0' && b.charAt(i) <= '9'){
                    bSum += b.charAt(i) - '0';
                }
            }
            if(aSum != bSum){
                return aSum - bSum;
            }
            return a.compareTo(b);
        });
        StringBuilder sb = new StringBuilder();
        for(String s : arr){
            sb.append(s).append("\n");
        }
        System.out.println(sb);
    }
}