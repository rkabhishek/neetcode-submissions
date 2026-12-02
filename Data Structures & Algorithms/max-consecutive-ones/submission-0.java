class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxLength = 0;
        int currLength = 0;

        for (int num : nums) {
            if (num == 1) {
                currLength++;
            } else {
                maxLength = Math.max(maxLength, currLength);
                currLength = 0;
            }
        }
        
        maxLength = Math.max(maxLength, currLength);
        
        return maxLength;
    }
}