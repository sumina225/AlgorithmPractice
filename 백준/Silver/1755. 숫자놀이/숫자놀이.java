import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.StringTokenizer;

public class Main {
    static class Pair{
        String a;
        String b;
        Pair(String a, String b){
            this.a = a;
            this.b = b;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        String[] arr = {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};

        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> a.b.compareTo(b.b));
        for(int i = n; i <= m; i++){
            String s = Integer.toString(i);
            StringBuilder sb = new StringBuilder();
            for(int j = 0; j < s.length(); j++){
                sb.append(arr[Integer.parseInt(s.charAt(j) + "")]);
            }
            pq.add(new Pair(s, sb.toString()));
        }
        StringBuilder sb = new StringBuilder();
        int count = 0;
        while(!pq.isEmpty()){
            sb.append(pq.poll().a);
            count++;
            if (count < 10) {
                sb.append(" ");
            } else {
                sb.append("\n");
                count = 0;
            }
        }
        System.out.println(sb);
    }
}