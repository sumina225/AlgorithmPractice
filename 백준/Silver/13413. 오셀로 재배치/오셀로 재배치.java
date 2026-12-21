import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int t = Integer.parseInt(br.readLine());
        for(int tc = 0; tc < t; tc++){
            int n = Integer.parseInt(br.readLine());
            String s1 = br.readLine();
            String s2 = br.readLine();
            int black = 0;
            int white = 0;
            for(int i = 0; i < n; i++){
                if(s1.charAt(i) != s2.charAt(i)){
                    if(s1.charAt(i) == 'B') black++;
                    else white++;
                }
            }
            int result = Math.min(black, white) + Math.abs(black - white);
            sb.append(result).append("\n");
        }
        System.out.println(sb);
    }
}