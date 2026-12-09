import java.util.Stack;
public class NextGreaterII{
    public int[] nextGreaterElements(int[] nums) {
        int n =nums.length;
        Stack<Integer> s = new Stack<>();
        int nxtGreater[] = new int[nums.length];
        for(int i=2*n-1;i>=0;i--){
            int idx = i%n;
            while(!s.isEmpty() && nums[s.peek()]<=nums[idx]){
                s.pop();
            }
            if(s.isEmpty()){
                nxtGreater[idx]=-1;
            }else{
                nxtGreater[idx] = nums[s.peek()];
            }
            s.push(idx);
        }  
        return nxtGreater; 
    }
    public static void main(String[] args) {
        NextGreaterII obj = new NextGreaterII();
        int nums[] = {1,2,1};
        int ans[] = obj.nextGreaterElements(nums);
        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i]+" ");
        }
    }
}