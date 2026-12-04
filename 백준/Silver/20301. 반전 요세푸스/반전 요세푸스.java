import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        Deque<Integer> deque = new ArrayDeque<>();
        for (int i = k+1; i <= n; i++) {
            deque.add(i);
        }
        for (int i = 1; i < k; i++) {
            deque.add(i);
        }
        int count = 0;
        boolean flag = false; // false -> right, true -> left
        int flagCount = 1;
        if(flagCount == m) {
            flag = !flag;
            flagCount = 0;
        }
        sb.append(k).append("\n");
        while(!deque.isEmpty()){
            count++;
            if(count == k){
                count = 0;
                if(!flag){
                    sb.append(deque.removeFirst()).append("\n");
                } else {
                    sb.append(deque.removeLast()).append("\n");
                }
                flagCount++;
                if(flagCount == m){
                    flag = !flag;
                    flagCount = 0;
                }
            } else {
                if(!flag){
                    deque.addLast(deque.removeFirst());
                } else {
                    deque.addFirst(deque.removeLast());
                }
            }

        }
        System.out.println(sb);
    }
}