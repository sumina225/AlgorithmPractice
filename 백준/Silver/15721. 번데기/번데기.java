import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int a = Integer.parseInt(br.readLine());
        int t = Integer.parseInt(br.readLine());
        int type = Integer.parseInt(br.readLine());
        int count = -1;
        int type0 = 0;
        int type1 = 0;
        int idx = 2;
        while(true){
            for(int i = 0; i < 2; i++){
                type0++;
                count++;
                if(type == 0 && type0 == t){
                    System.out.println(count % a);
                    return;
                }
                type1++;
                count++;
                if(type == 1 && type1 == t){
                    System.out.println(count % a);
                    return;
                }
            }
            for(int i = 0; i < idx; i++){
                type0++;
                count++;
                if(type == 0 && type0 == t){
                    System.out.println(count % a);
                    return;
                }
            }
            for(int i = 0; i < idx; i++){
                type1++;
                count++;
                if(type == 1 && type1 == t){
                    System.out.println(count % a);
                    return;
                }
            }
            idx++;
        }
    }
}
