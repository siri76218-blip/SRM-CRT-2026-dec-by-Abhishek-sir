class Solution {
    public int singleNonDuplicate(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            
           map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int j=0;
        while(j < nums.length){
            if(map.get(nums[j])!=2){
                break;
            }
            j++;
        }
        return nums[j];
        
    }
}