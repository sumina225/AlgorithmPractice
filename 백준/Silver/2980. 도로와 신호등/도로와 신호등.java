import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static class Pair {
        int a, b;
        Pair(int a, int b) {
            this.a = a;
            this.b = b;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int l = Integer.parseInt(st.nextToken());

        int pos = 0;
        Map<Integer, Pair> map = new HashMap<>();
        for(int i = 0; i < n; i++) {
           st = new StringTokenizer(br.readLine());
           map.put(Integer.parseInt(st.nextToken()), new Pair(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())));
        }
        int time = 0;
        while(pos < l){
            if(map.containsKey(pos)){
                Pair p = map.get(pos);
                int num = time % (p.a + p.b);
                if(num <= p.a){
                    time += p.a - num;
                }
            }
            time++;
            pos++;
        }
        System.out.println(time);
    }
}
