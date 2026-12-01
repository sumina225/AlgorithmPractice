import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String prev = br.readLine();
        String curr = br.readLine();
        boolean b = prev.compareTo(curr) < 0; // true는 inc
        for(int i = 2; i < n; i++){
            prev = curr;
            curr = br.readLine();
            if(b != (prev.compareTo(curr) < 0)){
                System.out.println("NEITHER");
                return;
            }
        }
        System.out.println(b ? "INCREASING" : "DECREASING");
    }
}
