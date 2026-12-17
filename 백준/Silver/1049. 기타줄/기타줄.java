import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int minPackage = Integer.MAX_VALUE;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            minPackage = Math.min(minPackage, a);
            min = Math.min(min, b);
        }
        if(min * 6  <= minPackage){
            System.out.println(min*n);
        } else {
            int result = minPackage * (n / 6);
            if(min*(n % 6) >= minPackage) {
                result += minPackage;
            } else {
                result += min*(n % 6);
            }
            System.out.println(result);
        }
    }
}