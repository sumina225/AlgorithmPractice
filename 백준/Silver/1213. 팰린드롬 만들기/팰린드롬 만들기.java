import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        int[] arr = new int[26];
        for(int i = 0; i < s.length(); i++) {
            arr[s.charAt(i) - 'A']++;
        }
        char[] c = new char[s.length()];
        int left = 0;
        int right = s.length() - 1;
        int idx = 0;
        while(left < right && idx < 26) {
            if(arr[idx] >= 2){
                c[left++] = (char)('A' + idx);
                c[right--] = (char)('A' + idx);
                arr[idx] -= 2;
            } else {
                idx++;
            }
        }
        if(left < right) {
            System.out.println("I'm Sorry Hansoo");
            return;
        }
        if(s.length() % 2 == 1){
            for(int i = 0; i < 26; i++){
                if(arr[i] == 1) {
                    c[s.length() / 2] = (char)('A' + i);
                    break;
                }
            }
        }
        System.out.println(new String(c));
    }
}