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

        for (int i = 1; i <= n; i++) {
            deque.addLast(i);
        }

        boolean reverse = false;
        int count = 0;

        while (!deque.isEmpty()) {
            int move = (k - 1) % deque.size();

            if (!reverse) {
                for (int i = 0; i < move; i++) {
                    deque.addLast(deque.removeFirst());
                }
                sb.append(deque.removeFirst()).append('\n');
            } else {
                for (int i = 0; i < move; i++) {
                    deque.addFirst(deque.removeLast());
                }
                sb.append(deque.removeLast()).append('\n');
            }

            if (++count == m) {
                reverse = !reverse;
                count = 0;
            }
        }

        System.out.print(sb);
    }
}