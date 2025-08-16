import java.util.*;

public class TriangleMinPath {
    public static int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] dp = new int[n];
        for (int i=0; i<n; i++) dp[i] = triangle.get(n-1).get(i);

        for (int i=n-2; i>=0; i--) {
            for (int j=0; j<=i; j++) {
                dp[j] = triangle.get(i).get(j) + Math.min(dp[j], dp[j+1]);
            }
        }
        return dp[0];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<List<Integer>> triangle = new ArrayList<>();
        for (int i=0; i<n; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j=0; j<=i; j++) row.add(sc.nextInt());
            triangle.add(row);
        }
        System.out.println(minimumTotal(triangle));
    }
}
