class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        numset = set(nums)
        longest = 0
        largest = 0

        for n in numset:
            if (n-1) not in numset:
                longest = 1
                while(n + longest) in numset:
                    longest += 1
            largest = max(longest, largest)
        return largest
