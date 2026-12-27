class Solution:
    def wordBreak(self, s: str, wordDict: List[str]) -> bool:
        words = set(wordDict)
        dp = [False] * (len(s) + 1)
        dp[0] = True

        for i in range(0, len(s)+1):
            for j in range(i, len(s) + 1):
                if dp[i] and s[i:j] in words:
                    dp[j] = True
                
        
        return dp[len(s)]

