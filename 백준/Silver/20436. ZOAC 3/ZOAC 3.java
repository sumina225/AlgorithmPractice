import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        char[][] arr = {{'q', 'w', 'e', 'r', 't', 'y', 'u', 'i', 'o', 'p'},{'a', 's', 'd', 'f', 'g', 'h', 'j', 'k', 'l'},{'z', 'x', 'c', 'v', 'b', 'n', 'm'}};
        char c1 = st.nextToken().charAt(0);
        int[] idx1 = new int[2];
        char c2 = st.nextToken().charAt(0);
        int[] idx2 = new int[2];
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < arr[i].length; j++) {
                if(arr[i][j] == c1) {
                    idx1[0] = i;
                    idx1[1] = j;
                }
                if(arr[i][j] == c2) {
                    idx2[0] = i;
                    idx2[1] = j;
                }
            }
        }
        String s = br.readLine();
        int count = 0;
        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int[] idx = new int[2];
            for(int j = 0; j < arr.length; j++) {
                for(int k = 0; k < arr[j].length; k++) {
                    if(arr[j][k] == c) {
                        idx[0] = j;
                        idx[1] = k;
                    }
                }
            }
            boolean flag = false; // false가 모음
            if(idx[0] == 0){
                if(idx[1] <= 4){
                    flag = true;
                }
            }else if(idx[0] == 1){
                if(idx[1] <= 4){
                    flag = true;
                }
            }else{
                if(idx[1] <= 3){
                    flag = true;
                }
            }

            if(flag) {
                count += Math.abs(idx1[0] - idx[0]) + Math.abs(idx1[1] - idx[1]);
                idx1[0] = idx[0];
                idx1[1] = idx[1];
            } else {
                count += Math.abs(idx2[0] - idx[0]) + Math.abs(idx2[1] - idx[1]);
                idx2[0] = idx[0];
                idx2[1] = idx[1];
            }
            count++;
        }
        System.out.println(count);
    }
}