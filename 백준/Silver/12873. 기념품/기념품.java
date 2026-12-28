import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        Deque<Integer> list = new ArrayDeque<>();
        for(int i = 1; i <= n; i++){
            list.addLast(i);
        }
        for(int i = 1; i < n; i++){
            long num = ((long) Math.pow(i, 3) - 1) % list.size();
            for(int j = 0; j < num; j++){
                list.addLast(list.pollFirst());
            }
            list.removeFirst();
        }
        System.out.println(list.pollFirst());
    }
}