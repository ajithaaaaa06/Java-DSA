public class LongestIncreasingSubsequence{
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] LIS = new int[n];
        for(int i=0;i<n;i++)
            LIS[i]=1;
        for(int i=1;i<n;i++){
            for(int j=0;j<i;j++){
                if(nums[i]>nums[j] && LIS[i] <LIS[j]+1)
                    LIS[i]=LIS[j]+1;
            }
        }
        int maxi=0;
        for(int i=0;i<n;i++){
            if(maxi < LIS[i])
                maxi=LIS[i];
        }
        return maxi; 
    }
    public static void main(String[] args) {
        LongestIncreasingSubsequence lis = new LongestIncreasingSubsequence();
        int[] nums = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println(lis.lengthOfLIS(nums)); // Output: 4
    }
}