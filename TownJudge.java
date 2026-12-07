public class TownJudge {
    public int findJudge(int n, int[][] trust) {
        int[] find = new int[n+1];
        for( int[] pair : trust){
            find[pair[0]]--;
            find[pair[1]]++;
        }
        for(int i=1;i<=n;i++){
            if(find[i] == n-1)
                return i;
        }
        return -1;    
    }
    public static void main(String[] args) {
        TownJudge tj = new TownJudge();
        int n = 3;
        int[][] trust = {{1,3},{2,3}};
        System.out.println(tj.findJudge(n, trust)); // Output: 3
    }
}