import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        cute : for(int tc = 0; tc < t; tc++){
            String s = br.readLine();
            Map<Character, Integer> map = new HashMap<>();
            for(int i = 0; i < s.length(); i++){
                map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
                if(map.get(s.charAt(i)) % 3 == 0){
                    if((i == s.length()-1 || s.charAt(i+1) != s.charAt(i))){
                        sb.append("FAKE").append("\n");
                        continue cute;
                    }
                    i++;
                }
            }
            sb.append("OK").append("\n");
        }
        System.out.println(sb);
    }
}