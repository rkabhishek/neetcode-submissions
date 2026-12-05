class Solution {
    public boolean confusingNumber(int n) {
        Map<Character, Character> mirrorMap = new HashMap<>();

        mirrorMap.put('0' ,'0');
        mirrorMap.put('1', '1');
        mirrorMap.put('8', '8');
        mirrorMap.put('6', '9');
        mirrorMap.put('9', '6');
        
        
        StringBuilder sb = new StringBuilder();
        
        String s = String.valueOf(n);
        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!mirrorMap.containsKey(ch)) {
                return false;
            }
            
            sb.append(mirrorMap.get(ch));
        }
        
        sb.reverse();
        return !sb.toString().equals(s);
    }
}
