import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int count = 0;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] order = {8, 5, 4, 9, 1, 7, 6, 3, 2, 0};

        for(int a : order){
            if(a == 0) continue;

            print(a, n, m);

            for(int b : order){
                print(a * 10 + b, n, m);
            }
        }

        System.out.println(sb);
    }

    static void print(int num, int n, int m){
        if(num < n || num > m) return;

        if(count > 0){
            sb.append(count % 10 == 0 ? "\n" : " ");
        }

        sb.append(num);
        count++;
    }
}