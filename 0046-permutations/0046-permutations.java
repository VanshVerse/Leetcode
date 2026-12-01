import java.util.*;
class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans =new ArrayList<>();
        
        solve(nums,0,ans);
        return ans;
    }
    void solve(int[] nums,int index,List<List<Integer>> ans){
        if(index==nums.length){
            List<Integer> temp = new ArrayList<>();

            for(int x:nums){
                temp.add(x);
            }
            ans.add(temp);
            return;
        }

        for(int i=index;i<nums.length;i++){
            //swap
            int t=nums[index];
            nums[index]=nums[i];
            nums[i]=t;

            solve(nums,index+1,ans);

            // undo
            t=nums[index];
            nums[index]=nums[i];
            nums[i]=t;
        }
    }
}