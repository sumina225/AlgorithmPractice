import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int t = Integer.parseInt(br.readLine());
        boolean[] arr = new boolean[100001];
        List<Integer> list = new ArrayList<>();
        for(int i = 2; i < 100001; i++){
            if(!arr[i]){
                list.add(i);
                for(int j = i*2; j < 100001; j+=i){
                    arr[j] = true;
                }
            }
        }
        for(int tc = 0; tc < t; tc++){
            int[][] arr2 = new int[list.size()][2];
            int n = Integer.parseInt(br.readLine());
            for(int i = 0; i < list.size(); i++){
                arr2[i][0] = list.get(i);
            }
            for(int i = 0; i < arr2.length; i++){
                while(n%list.get(i) == 0){
                    n /= list.get(i);
                    arr2[i][1]++;
                }
            }
            for(int i = 0; i < arr2.length; i++){
                if(arr2[i][1] > 0) sb.append(arr2[i][0]).append(" ").append(arr2[i][1]).append("\n");
            }
        }
        System.out.println(sb);
    }
}