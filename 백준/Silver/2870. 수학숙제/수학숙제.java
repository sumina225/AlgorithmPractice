import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        PriorityQueue<String> pq = new PriorityQueue<>((a, b) -> {
            if(a.length() != b.length()){
                return a.length() - b.length();
            }
            return a.compareTo(b);
        });

        for(int i = 0; i < n; i++){
            String s = br.readLine();

            for(int j = 0; j < s.length(); j++){
                if(s.charAt(j) >= '0' && s.charAt(j) <= '9'){
                    int idx = s.length() - 1;

                    for(int k = j + 1; k < s.length(); k++){
                        if(s.charAt(k) < '0' || s.charAt(k) > '9'){
                            idx = k - 1;
                            break;
                        }
                    }

                    while(j < idx && s.charAt(j) == '0'){
                        j++;
                    }

                    pq.add(s.substring(j, idx + 1));
                    j = idx;
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        while(!pq.isEmpty()){
            sb.append(pq.poll()).append("\n");
        }

        System.out.println(sb);
    }
}