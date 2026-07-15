class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        themap = {}
        for i in nums:
            themap[i] = 1 if i not in themap else themap[i] + 1

        res = [None] * k

        for i in range(k):
            maxFreq = 0
            maxKey = None

            for number, frequency in themap.items():
                if frequency > maxFreq:
                    maxKey = number
                    maxFreq = frequency

            res[i] = maxKey
            themap.pop(maxKey)

        return res
                    


        