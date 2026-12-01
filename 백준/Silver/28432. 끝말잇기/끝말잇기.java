import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String[] strings = new String[n];
        char start = '0';
        char end = '0';
        Set<String> set = new HashSet<>();
        for(int i=0;i<n;i++) {
            strings[i] = br.readLine();
            set.add(strings[i]);
        };
        for(int i=0;i<n;i++){
            if(strings[i].equals("?")){
                if(i != 0){
                    start = strings[i-1].charAt(strings[i-1].length()-1);
                }
                if(i != n-1){
                    end = strings[i+1].charAt(0);
                }
            }
        }
        int m = Integer.parseInt(br.readLine());
        for(int i=0;i<m;i++){
            String s = br.readLine();
            if(!set.contains(s)){
                if(start != '0' && s.charAt(0) != start){
                    if(start != s.charAt(0)){
                        continue;
                    }
                }
                if(end != '0' && s.charAt(s.length()-1) != end){
                    if(end != s.charAt(s.length()-1)){
                        continue;
                    }
                }
                System.out.println(s);
                return;
            }
        }
    }
}
