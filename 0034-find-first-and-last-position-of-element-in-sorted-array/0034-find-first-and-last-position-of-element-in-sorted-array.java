class Solution {
    public int[] searchRange(int[] nums, int target) {
        int left=0;
        int[] list = {-1,-1};
        int right=nums.length-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(target==nums[mid]){
                list[0]=mid;
                right=mid-1;
                
            }
            else if(target<nums[mid]){
                right=mid-1;
            }
            else{
                left=mid+1;
            }
            

        }
        // last position 
        left=0;
        right=nums.length-1;

        while(left<=right){
            int mid = left + (right - left) / 2;
            if(target==nums[mid]){
                list[1]=mid;
                left=mid+1;
            }
            else if(target>nums[mid]){
                left=mid+1;
            }
            else{
                right=mid-1;
                
            }
        }
        return list;
        
    }
}