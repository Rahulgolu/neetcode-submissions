class Solution {
    public boolean isPalindrome(String s) {
        int left= 0;
        int right= s.length()-1;

        while(left < right){
            // for left side special or space character
            while(left < right &&             !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }
      // for right side special or space character skip 
      while(left < right && !Character.isLetterOrDigit(s.charAt(right))){
        right--;
      }

            if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))){
                return false;
            }

            left++;
            right--;
        }
        return true;
    }
}
