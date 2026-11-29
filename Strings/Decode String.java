class Solution {
    int i = 0;
    public String decodeString(String s) {
        String ans = "";
        while (i < s.length() && s.charAt(i) != ']') {
            if (Character.isLetter(s.charAt(i))) {
                ans += s.charAt(i);
                i++;
            } 
            else {
                int num = 0;
                while (Character.isDigit(s.charAt(i))) {
                    num = num * 10 + (s.charAt(i) - '0');
                    i++;
                }
                i++; 
                String temp = decodeString(s);
                i++; 
                for (int j = 0; j < num; j++) {
                    ans += temp;
                }
            }
        }
        return ans;
    }
}
