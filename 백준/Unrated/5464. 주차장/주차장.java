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
        for (int i = 0; i < n; i++) {
            r[i] = Integer.parseInt(br.readLine());
        }
        int[] w = new int[m];
        for (int i = 0; i < m; i++) {
            w[i] = Integer.parseInt(br.readLine());
        }
        int[] now = new int[n];
        Arrays.fill(now, -1);
        int sum = 0;
        Deque<Integer> deque = new ArrayDeque<>();
        cute : for(int i = 0; i < 2*m; i++){
            int num = Integer.parseInt(br.readLine());
            if(num < 0){
                for(int j = 0; j < n; j++){
                    if(now[j] == (num * - 1) - 1){
                        now[j] = -1;
                        if(!deque.isEmpty()){
                            now[j] = deque.pollFirst() - 1;
                            sum += r[j] * w[now[j]];
                        }
                    }
                }
                continue;
            }
            for(int j = 0; j < n; j++){
                if(now[j] == -1){
                    now[j] = num-1;
                    sum += r[j] * w[num-1];
                    continue cute;
                }
            }
            deque.addLast(num);
        }
        System.out.println(sum);
    }
}