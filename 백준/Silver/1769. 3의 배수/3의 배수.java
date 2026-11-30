
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        if(s.length() == 1){
            int ans = Integer.parseInt(s);
            System.out.println(0);
            System.out.println(ans % 3 == 0 ? "YES" : "NO");
            return;
        }
        int num = 0;
        int count = 1;
        for(int i = 0; i < s.length(); i++){
            num += Integer.parseInt(s.charAt(i) + "");
        }
        while(num >= 10){
            String temp = num + "";
            num = 0;
            for(int i = 0; i < temp.length(); i++){
                num += Integer.parseInt(temp.charAt(i) + "");
            }
            count++;
        }
        System.out.println(count);
        System.out.println(num % 3 == 0 ? "YES" : "NO");
    }
}
