import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String s = br.readLine();
        String start = s.substring(0, s.indexOf("*"));
        String end = s.substring(s.indexOf("*") + 1);
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++){
            String str = br.readLine();
            int startIdx = str.indexOf(start);
            int endIdx = str.lastIndexOf(end);
            if(startIdx == 0 && endIdx == str.length() - end.length() && startIdx + start.length() <= endIdx){
                sb.append("DA").append("\n");
            }else {
                sb.append("NE").append("\n");
            }
        }
        System.out.println(sb);
    }
}