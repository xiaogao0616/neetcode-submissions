class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        a = set()
        left = 0
        maxlen = 0
        for i in range (len(s)):
            c = s[i]
            while (c in a):
                a.remove(s[left])
                left += 1
            a.add(c)
            maxlen = max(maxlen, i - left + 1)
        return maxlen        