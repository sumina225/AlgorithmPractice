import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        boolean flag = false;
        int count = 0;
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '0'){
                flag = true;
                count++;
            }
        }
        if(!flag){
            System.out.println(-1);
        } else {
            int sum = 0;
            for(int i = 0; i < s.length(); i++){
                sum += Integer.parseInt(s.substring(i, i+1));
            }
            if(sum % 3 != 0){
                System.out.println(-1);
            } else {
                char[] c = s.toCharArray();
                Arrays.sort(c);
                StringBuilder sb = new StringBuilder();
                for(int i = c.length - 1; i >= 0; i--){
                    sb.append(c[i]);
                }
                System.out.println(sb.toString());
            }
        }
    }
}