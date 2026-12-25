class Solution {
    public int trap(int[] height) {
        if (height.length < 3){
            return 0;
        }
        int n = height.length;
        int[] leftmost = new int[n];
        for (int i = 1; i < n; i++){
            leftmost[i] = Math.max(leftmost[i - 1], height[i - 1]);
        }
        int[] rightmost = new int[n];
        for (int i = n - 2; i >= 0; i--){
            rightmost[i] = Math.max(rightmost[i + 1], height[i + 1]);
        }
        int res = 0;
        for (int i = 0; i < n; i++){
            int water = Math.min(leftmost[i], rightmost[i]) - height[i];
            if (water > 0){
                res += water;
            }
        }
        return res;
    }
}
