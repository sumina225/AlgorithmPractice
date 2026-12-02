import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        boolean[][] field = new boolean[6][6];
        String prev = br.readLine();
        String first = prev;
        field[prev.charAt(0) - 'A'][prev.charAt(1) - '1'] = true;
        for(int i = 1; i < 36; i++) {
            String s = br.readLine();
            if(field[s.charAt(0) - 'A'][s.charAt(1) - '1']){
                System.out.println("Invalid");
                return;
            } else {
                if(Math.abs(s.charAt(0) - prev.charAt(0)) + Math.abs(s.charAt(1) - prev.charAt(1)) == 3 && Math.abs(s.charAt(0) - prev.charAt(0)) * Math.abs(s.charAt(1) - prev.charAt(1)) == 2){
                    field[s.charAt(0) - 'A'][s.charAt(1) - '1'] = true;
                    prev = s;
                } else {
                    System.out.println("Invalid");
                    return;
                }
                
            }
        }
        if(Math.abs(prev.charAt(0) - first.charAt(0)) + Math.abs(prev.charAt(1) - first.charAt(1)) == 3 && Math.abs(prev.charAt(0) - first.charAt(0)) * Math.abs(prev.charAt(1) - first.charAt(1)) == 2){
            System.out.println("Valid");
        } else {
            System.out.println("Invalid");
        }

    }
}
