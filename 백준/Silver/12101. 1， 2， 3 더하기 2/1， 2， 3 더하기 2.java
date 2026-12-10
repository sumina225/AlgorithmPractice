import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static int n;
    static int k;
    static int count = 0;
    static Deque<Integer> deque = new ArrayDeque<>();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        func(0);
        if(count < k){
            System.out.println(-1);
        }
    }

    static void func(int sum) {
        if(count == k) return;
        if(sum == n){
            count++;
            if(count == k) {
                StringBuilder sb = new StringBuilder();
                while(!deque.isEmpty()) {
                    sb.append(deque.pollFirst());
                    if(!deque.isEmpty()) sb.append("+");
                }
                System.out.println(sb);
            }
            return;
        }
        for(int i = 1; i <= 3; i++){
            if(sum + i <= n){
                deque.addLast(i);
                func(sum + i);
                deque.pollLast();
            }
        }
    }
}