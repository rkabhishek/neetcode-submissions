class Solution {
    public int removeElement(int[] nums, int val) {
        int read = 0;
        int write = 0;

        while (read < nums.length) {
            int x = nums[read];
            if (x != val) {
                nums[write] = x;
                write++;
            }

            read++;
        }

        return write;
    }
}