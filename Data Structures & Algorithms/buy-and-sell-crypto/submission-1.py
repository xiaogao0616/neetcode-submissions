class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        left = prices[0]
        maxProfit = 0
        for i in range(1, len(prices)):
            if prices[i] < left:
                left = prices[i]
            else:
                maxProfit = max(prices[i] - left, maxProfit)
        return maxProfit
        