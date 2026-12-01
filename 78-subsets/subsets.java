class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        solve(nums,0,new ArrayList<>(),ans);
        return ans;
        
    }
    void solve(int[] nums,int index,List<Integer> temp, List<List<Integer>> ans){
        if(index==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[index]);
        solve(nums,index+1,temp,ans);

        temp.remove(temp.size()-1);

        solve(nums,index+1,temp,ans);
    }
}