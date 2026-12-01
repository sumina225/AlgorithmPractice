import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String a = br.readLine();
        String b = br.readLine();
        int[] arr = {3, 2, 1, 2, 3, 3, 2, 3, 3, 2, 2, 1, 2, 2, 1, 2, 2, 2, 1, 2, 1, 1, 1, 2, 2, 1};
       List<Integer> list = new ArrayList<>();
        for(int i = 0; i < a.length(); i++){
            list.add(arr[a.charAt(i) - 'A']);
            list.add(arr[b.charAt(i) - 'A']);
        }
        while(list.size() > 2){
            List<Integer> newList = new ArrayList<>();
            for(int i = 0; i < list.size()-1; i ++){
                newList.add((list.get(i) + list.get(i + 1)) % 10);
            }
            list = newList;
        }
        int ans = list.get(0)*10 + list.get(1);
        System.out.println(list.get(0) + "" + list.get(1));
    }
}
