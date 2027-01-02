class Solution {
    public int secondHighest(String s) {
        
        int max = -1, secondmax = -1;
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                int digit = c - '0';       
                if (digit > max) {
                    secondmax = max;
                    max = digit;
                } else if (digit < max && digit > secondmax) {
                    secondmax = digit;
                }
            }
        }
        return secondmax;
    }
}
