class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length;
        int[] g = new int[n];

        g[n - 1] = -1;

        for (int i = n - 2; i >= 0; i--) {
            g[i] = Math.max(g[i + 1], arr[i + 1]);
        }
        
        return g;  
    }
}