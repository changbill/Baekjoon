import java.io.*;
import java.util.*;

public class Main {
    static boolean[] visited;
    static int[] printer;
    static int N, M;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        visited = new boolean[N+1];
        printer = new int[M+1];
        dfs(1);
    }

    static void dfs(int pos) {
        if(pos == M+1) {
            StringBuilder sb = new StringBuilder();
            for(int i = 1; i <= M; i++) {
                sb.append(printer[i]).append(' ');
            }
            System.out.println(sb.toString());
            return;
        }

        for(int i = 1; i <= N; i++) {
            if(visited[i]) continue;
            visited[i] = true;
            printer[pos] = i;
            dfs(pos+1);
            visited[i] = false;
        }
    }
}