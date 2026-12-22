import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        int[] arr = new int[4];
        Arrays.fill(arr, 13);
        char[] ch = {'P', 'K', 'H', 'T'};
        Set<String> set = new HashSet<>();
        for(int i = 0; i < s.length(); i += 3){
            if(set.contains(s.substring(i, i+3))){
                System.out.println("GRESKA");
                return;
            }
            set.add(s.substring(i, i+3));
            for(int j = 0; j < 4; j++){
                if(s.charAt(i) == ch[j]){
                    arr[j]--;
                }
            }
        }
        System.out.println(arr[0] + " " + arr[1] + " " + arr[2] + " " + arr[3]);

    }
}