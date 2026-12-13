class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i=0;
        int j=numbers.length-1;
        while(i<j){
            if(numbers[j]>target-numbers[i]){
                j--;
            }
            else if(numbers[j]<target-numbers[i]){
                i++;
            }
            else{
                int[] arr={i+1,j+1};
                return arr;
            }
            
        }
        return new int[]{};
        
    }
}