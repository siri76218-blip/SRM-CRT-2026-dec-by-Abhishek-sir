class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        subsetfunc(nums,ans,0, new ArrayList<>());
        Arrays.sort(nums);
        return ans;
    }
    public void subsetfunc(int[] nums,List<List<Integer>> ans,int indx,List<Integer> sublist ){
        ans.add(new ArrayList<>(sublist));
        for(int i=indx;i<nums.length;i++){
            if(i>indx && nums[i]==nums[i-1]){
                continue;
            }
            sublist.add(nums[i]);
            subsetfunc(nums,ans,i+1,sublist);
            sublist.remove(sublist.size()-1);
        }
    }
}