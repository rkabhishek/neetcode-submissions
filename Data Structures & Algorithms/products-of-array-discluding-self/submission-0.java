class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];


        int zeroIndex = -1;
        boolean multipleZeroes = false;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                if (zeroIndex != -1) {
                    multipleZeroes = true;
                    break;
                } else {
                    zeroIndex = i;
                }
            }
        }

        int prod = 1;
        if (multipleZeroes) {
            return result;
        }

        if (zeroIndex != -1) {
            for (int i = 0; i < n; i++) {
                if (i != zeroIndex) prod = prod * nums[i];
            }

            result[zeroIndex] = prod;
        } else {
            for (int num : nums) {
                prod = prod * num;
            }

            for (int i = 0; i < n; i++) {
                result[i] = prod / nums[i];
            }
        }


        return result;
    }
}  
