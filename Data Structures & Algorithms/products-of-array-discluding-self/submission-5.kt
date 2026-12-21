class Solution {
    fun productExceptSelf(nums: IntArray): IntArray {
        val n = nums.size
        val res = IntArray(n) { 1 }
        for (i in 1 until n) {
            res[i] = res[i - 1] * nums[i - 1] 
        }
        var suffix = 1
        for (i in n - 1 downTo 0) {
            res[i] *= suffix
            suffix *= nums[i]
        }
        return res
    }
}
