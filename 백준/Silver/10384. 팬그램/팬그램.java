import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        for(int tc = 1; tc <= t; tc++){
            int[] arr = new int[26];
            String s = br.readLine();
            for(int i = 0; i < s.length(); i++){
                if(s.charAt(i) >= 'a' && s.charAt(i) <= 'z'){
                    arr[s.charAt(i) - 'a']++;
                }else if(s.charAt(i) >= 'A' && s.charAt(i) <= 'Z'){
                    arr[s.charAt(i) - 'A']++;
                }
            }
            int min = Integer.MAX_VALUE;
            for(int i = 0; i < 26; i++){
                min = Math.min(min, arr[i]);
            }
            String ans = "";
            if(min == 0) {
                ans = "Not a pangram";
            } else if(min == 1) {
                ans = "Pangram!";
            } else if(min == 2) {
                ans = "Double pangram!!";
            } else {
                ans = "Triple pangram!!!";
            }
            sb.append("Case ").append(tc).append(": ").append(ans).append("\n");
        }
        System.out.println(sb);
    }
}
