import java.util.*;

public class LongestPathDAG {
    static List<List<Integer>> adj;
    static int[] dp;
    static boolean[] visited;

    static int dfs(int u) {
        if (dp[u] != -1) return dp[u];
        int maxLen = 0;
        for (int v : adj.get(u)) {
            maxLen = Math.max(maxLen, 1 + dfs(v));
        }
        return dp[u] = maxLen;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        adj = new ArrayList<>();
        for (int i=0; i<n; i++) adj.add(new ArrayList<>());
        for (int i=0; i<m; i++) {
            int u = sc.nextInt(), v = sc.nextInt();
            adj.get(u).add(v);
        }

        dp = new int[n];
        Arrays.fill(dp, -1);
        int ans = 0;
        for (int i=0; i<n; i++) ans = Math.max(ans, dfs(i));
        System.out.println(ans);
    }
}
