class Solution {

    public char nextGreatestLetter(char[] letters, char target) {

        int left=0,mid;
        int right=letters.length-1;

        while(left<=right){

            mid=left+(right-left)/2;

            if(target>=letters[mid]){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }

        if(left == letters.length){
            return letters[0];
        }

        return letters[left];
    }
}