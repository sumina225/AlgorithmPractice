import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String[] arr = new String[n];
        for (int i = 0; i < n; i++) {
            arr[i] = br.readLine();
        }
        cute : for(int i = 1; i < arr[0].length(); i++){
            for(int j = 0; j < n; j++){
                for(int k = j+1; k < n; k++){
                    if(arr[j].substring(arr[j].length()-i).equals(arr[k].substring(arr[k].length()-i))){
                        continue cute;
                    }
                }
            }
            System.out.println(i);
            return;
        }
        System.out.println(arr[0].length());
    }
}