import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        boolean flag = true;
        StringBuilder sb = new StringBuilder();
        StringBuilder temp = new StringBuilder();
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '<'){
                sb.append(temp.reverse());
                temp = new StringBuilder();
                sb.append("<");
                flag = false;
            } else if(s.charAt(i) == '>'){
                sb.append(temp);
                temp = new StringBuilder();
                sb.append(">");
                flag = true;
            } else if(s.charAt(i) == ' ' && flag == true){
                sb.append(temp.reverse());
                sb.append(" ");
                temp = new StringBuilder();
            } else if(flag == true) {
                temp.append(s.charAt(i));
            } else if(flag == false) {
                temp.append(s.charAt(i));
            }
        }
        sb.append(temp.reverse());
        System.out.println(sb);
    }
}