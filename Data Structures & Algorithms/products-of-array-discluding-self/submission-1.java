class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        
        int product = 1;
        int zeroCount = 0;
        for (int num : nums) {
            if (num == 0) {
                zeroCount++;
            } else {
                product *= num;
            }
        }
        
        if (zeroCount > 1) {
            return result;
        }
        
        if (zeroCount == 1) {
            for (int i = 0; i < n; i++) {
                result[i] = (nums[i] != 0) ? 0 : product;
            }
        } else {
            for (int i = 0; i < n; i++) {
                result[i] = product / nums[i];
            }
        }
        
        return result;
    }
}  
