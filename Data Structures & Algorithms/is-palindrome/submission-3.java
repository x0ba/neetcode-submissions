class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            while(right > left && !alphaNum(s.charAt(right))) {
                right--;
            }
            while(left < right && !alphaNum(s.charAt(left))) {
                left++;
            }
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right)))
                return false;
            right--; left++;
        }
        return true;
    }

    public boolean alphaNum(char c) {
        return(
            (c <= 'z' && c >= 'a') ||
            (c <= 'Z' && c >= 'A') ||
            (c <= '9' && c >= '0')
        );
    }
}
