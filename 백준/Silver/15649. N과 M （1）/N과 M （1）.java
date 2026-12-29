import java.io.*;
import java.util.*;

class Main {
    static StringBuilder sb = new StringBuilder();
    static int n, m;
    static int[] arr;
    static boolean[] visited;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        arr = new int[n+1];
        visited = new boolean[n+1];

        dfs(0, 0);

        System.out.println(sb.toString());
    }

    static void dfs(int now, int depth) {
        if(depth == m) {
            for(int i = 1; i <= m; i++) {
                sb.append(arr[i]).append(' ');
            }
            sb.append('\n');
            return;
        }

        for(int i = 1; i <= n; i++) {
            if(visited[i]) continue;
            arr[depth+1] = i;
            visited[i] = true;
            dfs(i, depth + 1);
            visited[i] = false;
        }
    }
}
