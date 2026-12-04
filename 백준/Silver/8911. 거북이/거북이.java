import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        int t = Integer.parseInt(br.readLine());
        for(int tc = 1; tc <= t; tc++){
            int xMax = 0;
            int xMin = 0;
            int yMax = 0;
            int yMin = 0;
            String s = br.readLine();
            int[] dx = {1,0,-1,0};
            int[] dy = {0,1,0,-1};
            int dir = 0;
            int x = 0;
            int y = 0;
            for(int i = 0; i < s.length(); i++){
                char c = s.charAt(i);
                switch(c){
                    case 'F':
                        x += dx[dir];
                        y += dy[dir];
                        break;
                    case 'B':
                        x -= dx[dir];
                        y -= dy[dir];
                        break;
                    case 'L':
                        dir = (dir + 3) % 4;
                        break;
                    case 'R':
                        dir = (dir + 1) % 4;
                        break;
                }
                xMax = Math.max(xMax, x);
                yMax = Math.max(yMax, y);
                xMin = Math.min(xMin, x);
                yMin = Math.min(yMin, y);
            }
            sb.append((xMax - xMin) * (yMax - yMin)).append("\n");
        }
        System.out.println(sb);
    }
}