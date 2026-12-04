import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        Deque<Integer> queue = new ArrayDeque<>();
        int[] arr = new int[n+1];
        for(int i=0;i<n;i++){
            queue.add(i);
        }
        int num = 1;
        while(!queue.isEmpty()){
            for(int i = 0; i < num; i++){
                queue.addLast(queue.removeFirst());
            }
            arr[queue.poll()] = num++;

        }
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<n;i++){
            sb.append(arr[i]).append(" ");
        }
        sb.deleteCharAt(sb.length()-1);
        System.out.println(sb);
    }
}