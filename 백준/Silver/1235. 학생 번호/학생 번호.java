import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        String[] arr = new String[n];

        for(int i = 0; i < n; i++){
            arr[i] = br.readLine();
        }

        int len = arr[0].length();

        cute : for(int i = 1; i <= len; i++){
            Set<String> set = new HashSet<>();

            for(int j = 0; j < n; j++){
                if(!set.add(arr[j].substring(len - i))){
                    continue cute;
                }
            }

            System.out.println(i);
            return;
        }
    }
}