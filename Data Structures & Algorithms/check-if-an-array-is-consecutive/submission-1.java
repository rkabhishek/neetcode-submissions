class Solution {
    public boolean isConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int min = 100001;

        for (int num : nums) {
            if (num < min) {
                min = num;
            }
            set.add(num);
        }

        for (int i = min; i <= min + nums.length - 1; i++) {
            if (!set.contains(i)) {
                return false;
            }
        }

        return true;
    }
}
