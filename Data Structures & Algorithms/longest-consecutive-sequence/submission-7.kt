class Solution {
    fun longestConsecutive(nums: IntArray): Int {
        val s = nums.toHashSet()
        var maxLen = 0
        for (num in s) {
            if (num - 1 !in s) {
                var len = 1
                while (num + len in s) len++
                maxLen = maxOf(maxLen, len)
            }
        }
        return maxLen
    }
}
