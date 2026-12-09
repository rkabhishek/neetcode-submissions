class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length;
        int curr = arr[n - 1];
        arr[n - 1] = -1;
        
        for (int i = n - 2; i >= 0; i--) {
            int max = Math.max(curr, arr[i + 1]);
            curr = arr[i];
            arr[i] = max;
        }

        return arr;
    }
}