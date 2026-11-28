class Solution {
    public boolean isDecomposable(String s) {
        int streakLen = 1;
        boolean foundLen2 = false;
        char currentChar = s.charAt(0);

        for (int i = 1; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == currentChar) {
                streakLen++;
            } else {
                if (streakLen % 3 == 1) {
                    return false;
                } else if (streakLen % 3 == 2) {
                    if (!foundLen2) {
                        foundLen2 = true;
                    } else {
                        return false;
                    }
                }

                streakLen = 1;
                currentChar = ch;
            }
        }

       if (streakLen % 3 == 2) {
           return !foundLen2;
       }

       if (streakLen % 3 == 1) {
           return false;
       } else {
           return foundLen2;
       }
    }
}
