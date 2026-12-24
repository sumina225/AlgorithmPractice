import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder ans = new StringBuilder();
        for(int tc = 0; tc < t; tc++){
            int n = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            Deque<Character> deque = new ArrayDeque<>();
            char c = st.nextToken().charAt(0);
            deque.add(c);
            for(int i = 0; i < n-1; i++){
                char temp = st.nextToken().charAt(0);
                if(temp <= deque.peekFirst()){
                    deque.addFirst(temp);
                } else {
                    deque.addLast(temp);
                }
            }
            StringBuilder sb = new StringBuilder();
            for(char ch : deque){
                sb.append(ch);
            }
            ans.append(sb).append("\n");
        }
        System.out.println(ans);
    }
}