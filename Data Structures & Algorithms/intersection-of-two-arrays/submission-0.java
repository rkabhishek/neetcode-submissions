class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> smallerValues = new HashSet<>();
        Set<Integer> common = new HashSet<>();

        int[] smaller;
        int[] larger;

        if (nums1.length < nums2.length) {
            smaller = nums1;
            larger = nums2;
        } else {
            smaller = nums2;
            larger = nums1;
        }

        for (int num : smaller) {
            smallerValues.add(num);
        }


        for (int num : larger) {
            if (smallerValues.contains(num)) {
                common.add(num);
            }
        }

        return common.stream().mapToInt(Integer::intValue).toArray();
    }
}