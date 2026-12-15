import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    static boolean flag;
    static int[] selected = new int[3];
    static List<Integer> list;
    static int k;
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        boolean[] arr = new boolean[1000];
        for(int i = 2; i < 1000; i++){
            if(arr[i]) continue;
            for(int j = i*2; j < 1000; j+=i){
                arr[j] = true;
            }
        }
        list = new ArrayList<>();
        for(int i = 2; i < 1000; i++){
            if(!arr[i]) list.add(i);
        }
        for(int tc = 0; tc < t; tc++){
            k = Integer.parseInt(br.readLine());
            flag = false;
            func(0, 0);
            if(!flag) sb.append("0\n");
        }
        System.out.println(sb);
    }

    static void func(int depth, int sum) {
        if(depth == 3){
            if(sum == k){
                flag = true;
                for(int i = 0; i < 3; i++){
                    sb.append(selected[i]).append(" ");
                }
                sb.append("\n");
            }
            return;
        }
        for(int i = 0; i < list.size(); i++){
            if(!flag){
                selected[depth] = list.get(i);
                func(depth+1, sum+selected[depth]);
            }
        }
    }

}