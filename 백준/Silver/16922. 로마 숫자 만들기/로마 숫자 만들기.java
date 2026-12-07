import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static int n;

    static int[] arr = {1,5,10,50};
    static Set<Integer> set = new HashSet<>();
    static boolean[][] visited = new boolean[20][1001];
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        func(0,0);
        System.out.println(set.size());
    }

    static void func(int depth, int sum){
        if(depth == n){
           set.add(sum);
           return;
        }
        if(visited[depth][sum]) {
            return;
        }
        visited[depth][sum] = true;
        for(int i = 0; i < arr.length; i++){
            func(depth+1, sum+arr[i]);
        }

    }
}