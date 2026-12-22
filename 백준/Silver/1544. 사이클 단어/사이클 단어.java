import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        Set<String> set = new HashSet<>();
        int count = 0;
        cute : for(int i = 0; i < n; i++){
            String s = br.readLine();
            if(i > 0){
                for(int j = 0; j < s.length(); j++){
                    if(set.contains(s.substring(j) + s.substring(0, j))){
                        continue cute;
                    }
                }
                count++;
                set.add(s);
            } else {
                set.add(s);
                count++;
            }
        }
        System.out.println(count);
    }
}