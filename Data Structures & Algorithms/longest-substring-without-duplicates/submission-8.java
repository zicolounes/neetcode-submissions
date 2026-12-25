class Solution {
    public int lengthOfLongestSubstring(String s) {
        int best = 0;
        int currbest = 0;
        
        for(int i = 0; i < s.length(); i++){
            HashSet<Character> set = new HashSet<>();
            currbest=0;
            for(int j = i; j < s.length();j++){
                
                if(!set.contains(s.charAt(j))){
                    currbest++;
                    set.add(s.charAt(j));
                } else {
                    break;
                }
                
               
            }
             best = Math.max(best, currbest);
        }


    return best;



    }
}
