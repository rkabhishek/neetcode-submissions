class Solution {
    public boolean isValid(String s) {
        int n = s.length();
        Map<Character, Character> pairs = new HashMap<>();
        pairs.put(']', '[');
        pairs.put('}', '{');
        pairs.put(')', '(');

        char[] paren = new char[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (ch == '[' || ch == '{' || ch == '(') {
                top++;
                paren[top] = ch;
            } else if (ch == ']' || ch == '}' || ch == ')') {
                if (top == - 1 || paren[top] != pairs.get(ch)) {
                    return false;
                }
                top--;
            } else {
                throw new IllegalArgumentException("Invalid input: only the following characters are allowed: {}, [], ()");
            }
        }

        return top == -1;
    }
}
