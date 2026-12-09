import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int k;
    static long max = Long.MIN_VALUE;
    static long min = Long.MAX_VALUE;
    static char[] arr;
    static boolean[] visited = new boolean[10];
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        k = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        arr = new char[k];
        for(int i=0;i<k;i++) {
            arr[i] = st.nextToken().charAt(0);
        }
        func(0);
        String s1 = String.format("%0"+(k+1)+"d", max);
        String s2 = String.format("%0"+(k+1)+"d", min);
        System.out.println(s1 + "\n" + s2);

    }

    static void func(int depth){
        if(depth == k + 1) {
            max = Math.max(max, Long.parseLong(sb.toString()));
            min = Math.min(min, Long.parseLong(sb.toString()));
            return;
        }
        for(int i=0;i<=9;i++) {
            if(visited[i]) continue;
            if(depth == 0){
                sb.append(i);
                visited[i] = true;
                func(depth+1);
                visited[i] = false;
                sb.deleteCharAt(sb.length()-1);
            } else {
                if(arr[depth - 1] == '>') {
                    if(i < sb.charAt(sb.length()-1) - '0') {
                        sb.append(i);
                        visited[i] = true;
                        func(depth+1);
                        visited[i] = false;
                        sb.deleteCharAt(sb.length()-1);
                    }
                } else {
                    if(i > sb.charAt(sb.length()-1) - '0') {
                        sb.append(i);
                        visited[i] = true;
                        func(depth+1);
                        visited[i] = false;
                        sb.deleteCharAt(sb.length()-1);
                    }
                }
            }
        }
    }

}