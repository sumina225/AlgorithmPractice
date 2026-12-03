import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        for(int tc=0;tc<t;tc++){
            int n = Integer.parseInt(br.readLine());
            int[] arr = new int[n];
            for(int i=0;i<n;i++){
                arr[i] = Integer.parseInt(br.readLine()) - 1;
            }
            boolean flag = false;
            flag = arr[0] == n-1 ? true : false;
            Set<Integer> visited = new HashSet<>();
            visited.add(0);
            int num = arr[0];
            int count = 1;
            if(num == n-1){
                System.out.println(1);
                continue;
            }
            while(visited.contains(num) == false){
                count++;
                visited.add(num);
                if(arr[num] == n-1){
                    flag = true;
                    break;
                }
                num = arr[num];
            }
            if(!flag){
                System.out.println(0);
            } else {
                System.out.println(count);
            }
        }

    }
}