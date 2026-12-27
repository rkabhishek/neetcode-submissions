class Solution {
    public String removeVowels(String s) {
        String vowels = "aeiouAEIOU";

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (vowels.indexOf(ch) == -1) {
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}
