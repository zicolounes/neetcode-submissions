class Solution:
    def longestPalindrome(self, s: str) -> str:
        def expand(l,r):
            while l >= 0 and r < len(s) and s[l] == s[r]:
                l = l-1
                r = r+1
            return s[l + 1:r]
        
        best = ""
        for i in range(len(s)):
            best = max(best, expand(i,i), expand(i,i+1), key=len)
        return best