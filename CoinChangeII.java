public class CoinChangeII{
    public int change(int amount, int[] coins) {
        int[] dp = new int[amount+1];
        dp[0] =1;
        for(int coin : coins){
            for(int i=coin;i<=amount;i++){
                dp[i] += dp[i-coin];
            }
        }
        return dp[amount];    
    }
    public static void main(String[] args) {
        CoinChangeII cc = new CoinChangeII();
        int amount = 5;
        int[] coins = {1, 2, 5};
        System.out.println(cc.change(amount, coins)); // Output: 4
    }
}