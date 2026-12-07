import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static int[] arr;
    static int k;
    static Set<String> set = new HashSet<>();
    static boolean[] visited;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        k = Integer.parseInt(br.readLine());
        arr = new int[n];
        visited = new boolean[n];
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }
        func(0, new StringBuilder());
        System.out.println(set.size());
    }

    static void func(int depth, StringBuilder sb){
        if(depth == k){
            set.add(sb.toString());
            return;
        }
        for(int i = 0; i < arr.length; i++) {
            if(!visited[i]) {
                visited[i] = true;
                StringBuilder sb1 = new StringBuilder(sb);
                sb1.append(arr[i]);
                func(depth + 1, sb1);
                visited[i] = false;
            }
        }
    }
}