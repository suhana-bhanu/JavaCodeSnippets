import java.util.*;

public class MinCoinChange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of coin types: ");
        int n = sc.nextInt();
        
        int[] coins = new int[n];
        System.out.println("Enter coin values:");
        for(int i=0;i<n;i++) coins[i] = sc.nextInt();
        
        System.out.print("Enter target amount: ");
        int amount = sc.nextInt();
        
        int[] dp = new int[amount+1];
        Arrays.fill(dp, amount+1);
        dp[0] = 0;
        
        for(int i=1;i<=amount;i++){
            for(int c: coins){
                if(i-c >= 0){
                    dp[i] = Math.min(dp[i], 1+dp[i-c]);
                }
            }
        }
        
        System.out.println("Minimum coins required = " + (dp[amount] > amount ? -1 : dp[amount]));
    }
}
