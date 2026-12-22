class Solution {
    public boolean isPalindrome(String s) {
        int leftPtr = 0;
        int rightPtr = s.length() - 1;
        while (leftPtr < rightPtr){
            while (leftPtr < s.length() && !Character.isLetterOrDigit(s.charAt(leftPtr))){
                 leftPtr++;
            }
            while (rightPtr > -1 && !Character.isLetterOrDigit(s.charAt(rightPtr))){
                rightPtr--;
            }
            if (leftPtr >= rightPtr){
                return true;
            }
            if (Character.toLowerCase(s.charAt(leftPtr)) != Character.toLowerCase(s.charAt(rightPtr))){
                return false;
            }
            leftPtr++;
            rightPtr--;
        }
        return true;
    }
}
