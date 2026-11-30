
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        boolean flag = true;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) == 'p') {
                if(i == s.length()-1){
                    flag = false;
                    break;
                } else {
                    if(s.charAt(i+1) == 'i') {
                        i++;
                    } else {
                        flag = false;
                        break;
                    }
                }
            } else if(s.charAt(i) == 'k') {
                if(i ==  s.length()-1) {
                    flag = false;
                    break;
                } else {
                    if(s.charAt(i+1) == 'a') {
                        i++;
                    } else {
                        flag = false;
                        break;
                    }
                }
            } else if(s.charAt(i) == 'c') {
                if(i >= s.length() - 2){
                    flag = false;
                    break;
                } else {
                    if(s.charAt(i+1) == 'h' && s.charAt(i+2) == 'u') {
                        i+=2;
                    } else {
                        flag = false;
                        break;
                    }
                }
            } else {
                flag = false;
                break;
            }
        }
        if(flag){
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
