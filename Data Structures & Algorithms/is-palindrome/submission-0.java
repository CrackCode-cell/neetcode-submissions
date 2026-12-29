class Solution {
    public boolean isPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            // Skip non-alphanumeric characters on the left
            if (!Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }

            // Skip non-alphanumeric characters on the right
            else if (!Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            // Compare the two characters
            else {
                char leftChar = Character.toLowerCase(s.charAt(left));
                char rightChar = Character.toLowerCase(s.charAt(right));

                if (leftChar != rightChar) {
                    return false;
                }

                left++;
                right--;
            }
        }

        return true;
    }
}