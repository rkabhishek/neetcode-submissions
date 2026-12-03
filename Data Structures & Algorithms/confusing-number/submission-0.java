class Solution {
    public boolean confusingNumber(int n) {
         Map<Integer, Integer> mirrorMap = Map.of(
            0, 0,
            1, 1,
            6, 9,
            8, 8,
            9, 6
         );

         int temp = n;
         int afterRotation = 0;

         while (temp > 0) {
            int rem = temp % 10;
            int mirror = mirrorMap.getOrDefault(rem, -1);
            if (mirror == -1) {
                return false;
            }

            afterRotation = afterRotation * 10 + mirror;
            temp /= 10;
         }

         return afterRotation != n;
    }
}
