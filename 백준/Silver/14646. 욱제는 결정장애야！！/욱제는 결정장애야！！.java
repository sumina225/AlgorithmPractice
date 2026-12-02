import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int max = 0;
        Set<Integer> set = new HashSet<>();
        for(int i = 0; i < 2*n; i++) {
            int a = Integer.parseInt(st.nextToken());
            if(set.contains(a)) {
                set.remove(a);
            } else {
                set.add(a);
            }
            max = Math.max(max, set.size());
        }
        System.out.println(max);
    }
}
