class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] stack = new int[n];
        int[] answer = new int[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            if (top == -1 || temperatures[stack[top]] >= temperatures[i]) {
                top++;
                stack[top] = i;
            } else {
                while (top != -1 && temperatures[stack[top]] < temperatures[i]) {
                    answer[stack[top]] = i - stack[top];
                    top--;
                }

                top++;
                stack[top] = i;
            }
        }

        while (top != -1) {
            answer[stack[top]] = 0;
            top--;
        }

        return answer;
    }
}
