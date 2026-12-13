class Solution {
    public int maxProduct(int[] nums) {
        int prefix_prod=1;
        int max_prod=nums[0];
        int i=0;
        int j=0;
        while(i<nums.length){
            prefix_prod*=nums[j];
            if(prefix_prod>max_prod){
                max_prod=prefix_prod;
            }
            j++;
            if(j==nums.length){
                i++;
                j=i;
                prefix_prod=1;
            }   
        }
        return max_prod;
    }
}