import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String[] s = br.readLine().split(" ");
        Set<String> set = new HashSet<>();
        for(String str : s) {
            if(str.endsWith("Cheese")){
                set.add(str);
            }
        }
        if(set.size() >= 4){
            System.out.println("yummy");
        } else {
            System.out.println("sad");
        }
    }
}
