import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static class Pair {
        int num;
        int cnt;
        int idx;

        Pair(int num, int cnt, int idx) {
            this.num = num;
            this.cnt = cnt;
            this.idx = idx;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int m = Integer.parseInt(br.readLine());

        Map<Integer, Pair> map = new TreeMap<>();

        TreeSet<Pair> set = new TreeSet<>((a, b) -> {
            if(a.cnt == b.cnt){
                return Integer.compare(a.idx, b.idx);
            }
            return Integer.compare(a.cnt, b.cnt);
        });

        StringTokenizer st = new StringTokenizer(br.readLine());

        for(int i = 0; i < m; i++){
            int num = Integer.parseInt(st.nextToken());

            if(map.containsKey(num)){
                Pair p = map.get(num);

                set.remove(p);
                p.cnt++;
                set.add(p);

                continue;
            }

            if(map.size() == n){
                Pair p = set.pollFirst();
                map.remove(p.num);
            }

            Pair p = new Pair(num, 1, i);

            map.put(num, p);
            set.add(p);
        }

        StringBuilder sb = new StringBuilder();

        for(int num : map.keySet()){
            sb.append(num).append(" ");
        }

        System.out.println(sb);
    }
}