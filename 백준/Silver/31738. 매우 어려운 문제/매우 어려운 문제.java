import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        long n = Long.parseLong(st.nextToken());
        long m = Long.parseLong(st.nextToken());
        long num = 1;
        if(n >= m){
            System.out.println(0);
            return;
        }
        for(long i = 1; i <= n; i++){
            num = (num*i) % m;
        }
        System.out.println(num);
    }
}