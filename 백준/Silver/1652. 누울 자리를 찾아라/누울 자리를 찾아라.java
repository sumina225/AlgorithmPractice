
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String[] arr = new String[n];
        int ans1 = 0;
        int ans2 = 0;
        for(int i = 0; i < n; i++) {
            arr[i] = br.readLine();
            boolean noob = false;
            for(int j = 1; j < n; j++) {
                if(arr[i].charAt(j) == '.' && arr[i].charAt(j-1) == '.'){
                    if(j != n-1){
                        noob = true;
                    } else {
                        ans1++;
                    }

                } else if(arr[i].charAt(j) == 'X'){
                    if(noob){
                        ans1++;
                        noob = false;
                    }
                }
            }
        }
        for(int i = 0; i < n; i++) {
            boolean noob = false;
            for(int j = 1; j < n; j++){
                if(arr[j].charAt(i) == '.' && arr[j-1].charAt(i) == '.'){
                    if(j != n-1){
                        noob = true;
                    } else {
                        ans2++;
                    }

                } else if(arr[j].charAt(i) == 'X'){
                    if(noob){
                        ans2++;
                        noob = false;
                    }
                }
            }
        }
        System.out.println(ans1 + " " + ans2);
    }
}
