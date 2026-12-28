import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Main {

    static class Pair{
        int r,c;
        Pair(int r,int c){
            this.r = r;
            this.c = c;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String s = br.readLine();
        int[] dr = {1,0,-1,0};
        int[] dc = {0,-1,0,1};
        int dir = 0;
        int minR = 0;
        int minC = 0;
        int maxR = 0;
        int maxC = 0;
        int nr = 0;
        int nc = 0;
        Set<Pair> set = new HashSet<>();
        set.add(new Pair(0,0));
        for(int i=0;i<n;i++){
            if(s.charAt(i) == 'R'){
                dir = (dir+1)%4;
            } else if(s.charAt(i) == 'L'){
                dir = (dir+3)%4;
            } else if(s.charAt(i) == 'F'){
                nr += dr[dir];
                nc += dc[dir];
                minR = Math.min(minR,nr);
                minC = Math.min(minC,nc);
                maxR = Math.max(maxR,nr);
                maxC = Math.max(maxC,nc);
                set.add(new Pair(nr,nc));
            }
        }
        char[][] map = new char[maxR-minR+1][maxC-minC+1];
        for(int i=0;i<map.length;i++){
            Arrays.fill(map[i],'#');
        }
        for(Pair p : set){
            map[p.r-minR][p.c-minC] = '.';
        }
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<map.length;i++){
            sb.append(map[i]).append("\n");
        }
        System.out.println(sb);
    }
}