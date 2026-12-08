public class LongestCommonSequence {
    public int longestCommonSubsequence(String text1, String text2) {
        int m=text1.length();
        int n=text2.length();
        int[][] LCS = new int[n+1][m+1];
        for(int i=0;i<=n;i++){
            for(int j=0;j<=m;j++){
                LCS[i][j] = 0;
            }
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(text1.charAt(j-1)==text2.charAt(i-1))
                    LCS[i][j] = LCS[i-1][j-1]+1;
                else
                    LCS[i][j]=Math.max(LCS[i][j-1],LCS[i-1][j]);
            }
        }
        return LCS[n][m];

    }
    public static void main(String[] args) {
        LongestCommonSequence lcs = new LongestCommonSequence();
        String text1 = "abcde";
        String text2 = "ace";
        System.out.println(lcs.longestCommonSubsequence(text1, text2)); // Output: 3
    }
}