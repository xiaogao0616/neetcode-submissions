class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        s = set(nums)
        maxLen = 0;
        for num in s:
            leng = 1
            if num - 1 in s:
                leng = 1
            else:
                temp = num
                while temp + 1 in s:
                    leng += 1
                    temp += 1
            if leng > maxLen:
                maxLen = leng
        return maxLen
        