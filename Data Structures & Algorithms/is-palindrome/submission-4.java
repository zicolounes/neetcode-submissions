class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while(left < right){
        while(!Character.isLetterOrDigit(s.charAt(left))){
        if(left + 1 > right){
            return true;
        }
        left++;
        }
        while(!Character.isLetterOrDigit(s.charAt(right))){
        right--;
        }
        
        // System.out.print("Left Pointer is at " + s.charAt(left) + " and Right Pointer is at " + s.charAt(right));

        if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))){
            return false;
        }
            left++;
            right--;
        }
        
        return true;
    }
}
