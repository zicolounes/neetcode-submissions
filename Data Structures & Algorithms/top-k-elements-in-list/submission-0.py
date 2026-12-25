import heapq
class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        freq = {}
        result = []

        for num in nums:
            freq[num] = freq.get(num, 0) + 1

        max_heap = [(-freq, num) for num, freq in freq.items()]
        heapq.heapify(max_heap)

        for _ in range(k):
            result.append(heapq.heappop(max_heap)[1])

        return result