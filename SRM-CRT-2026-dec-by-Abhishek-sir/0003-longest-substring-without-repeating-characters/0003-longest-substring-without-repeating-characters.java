class Solution {
    public int lengthOfLongestSubstring(String s) {
        char[] ch = s.toCharArray();

        int i = 0;
        int j = 0;
        int count = 0;
        int max = 0;

        while(j < ch.length) {
            count = 0;

            for(int k = i; k < j; k++) {
                if(ch[k] == ch[j]) {
                    i = k + 1;
                    break;
                }
            }

            count = j - i + 1;

            max = Math.max(max, count);

            j++;
        }

        return max;
    }
}