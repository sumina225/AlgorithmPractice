import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        char[] arr = new char[n];
        Arrays.fill(arr, '?');
        int[] move = new int[k];
        char[] al = new char[k];
        for(int i = 0; i < k; i++) {
            st = new StringTokenizer(br.readLine());
            move[i] = Integer.parseInt(st.nextToken());
            al[i] = st.nextToken().charAt(0);
        }
        int idx = 0;
        arr[0] = al[k-1];
        Set<Character> set = new HashSet<>();
        set.add(al[k-1]);
        for(int i = k-2; i >= 0; i--){
            idx = (idx + move[i+1]) % n;

            if(arr[idx] == '?'){
                if(set.contains(al[i])){
                    System.out.println("!");
                    return;
                }

                arr[idx] = al[i];
                set.add(al[i]);

            } else if(arr[idx] != al[i]){
                System.out.println("!");
                return;
            }
        }
        System.out.println(String.valueOf(arr));
    }
}
