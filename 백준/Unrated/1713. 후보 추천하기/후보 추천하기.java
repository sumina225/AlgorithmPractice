import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static class Pair{
        int cnt;
        int idx;
        Pair(int cnt, int idx){
            this.cnt = cnt;
            this.idx = idx;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int m = Integer.parseInt(br.readLine());
        Map<Integer, Pair> map = new HashMap<>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < m; i++){
            int num = Integer.parseInt(st.nextToken());
            int idx = -1;
            int min = m + 1;
            int minIdx = -1;
            if(map.containsKey(num)){
                map.get(num).cnt++;
                continue;
            }
            if(map.size() >= n){
                for(Map.Entry<Integer, Pair> entry : map.entrySet()){
                    if(entry.getValue().cnt < min){
                        min = entry.getValue().cnt;
                        idx = entry.getKey();
                        minIdx = entry.getValue().idx;
                    }else if(entry.getValue().cnt == min && entry.getValue().idx < minIdx){
                        idx = entry.getKey();
                        minIdx = entry.getValue().idx;
                    }
                }
                map.remove(idx);
            }
            map.put(num, new Pair(1, i));
        }
        int[] nums = new int[n];
        int idx = 0;
        for(Map.Entry<Integer, Pair> entry : map.entrySet()){
            nums[idx++] = entry.getKey();
        }
        Arrays.sort(nums);
        StringBuilder sb = new StringBuilder();
        for(int num : nums){
            if(num == 0) continue;
            sb.append(num).append(" ");
        }
        sb.deleteCharAt(sb.length() - 1);
        System.out.println(sb.toString());
    }
}