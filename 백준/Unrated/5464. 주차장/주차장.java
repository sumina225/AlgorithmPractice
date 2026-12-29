import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] r = new int[n];
        int[] w = new int[m + 1];
        int[] position = new int[m + 1];

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        Deque<Integer> deque = new ArrayDeque<>();

        for(int i = 0; i < n; i++){
            r[i] = Integer.parseInt(br.readLine());
            pq.offer(i);
        }

        for(int i = 1; i <= m; i++){
            w[i] = Integer.parseInt(br.readLine());
        }

        long sum = 0;

        for(int i = 0; i < 2 * m; i++){
            int num = Integer.parseInt(br.readLine());

            if(num > 0){
                if(pq.isEmpty()){
                    deque.offerLast(num);
                } else {
                    int idx = pq.poll();
                    position[num] = idx;
                    sum += (long) r[idx] * w[num];
                }
            } else {
                int idx = position[-num];

                if(deque.isEmpty()){
                    pq.offer(idx);
                } else {
                    int next = deque.pollFirst();
                    position[next] = idx;
                    sum += (long) r[idx] * w[next];
                }
            }
        }

        System.out.println(sum);
    }
}