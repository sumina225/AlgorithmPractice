import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> b-a);
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i=0;i<n;i++){
            pq.add(Integer.parseInt(st.nextToken()));
        }
        int ans = 0;
        while(pq.size() > 1){
            int num1 = pq.poll();
            int num2 = pq.poll();
            if(!pq.isEmpty()) {
                num1 = num1 - (num2-pq.peek()+1);
                ans += num2-pq.peek()+1;
                num2 = pq.peek()-1;
            } else {
                num1 = num1 - num2;
                ans += num2;
                num2 = 0;
            }
            if(num1 != 0){
                pq.add(num1);
            }
            if(num2 != 0){
                pq.add(num2);
            }
        }
        if(!pq.isEmpty()){
            ans += pq.poll();
        }
        System.out.println(ans > 1440 ? -1 : ans);
    }
}