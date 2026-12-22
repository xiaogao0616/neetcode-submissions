class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0){
            return 0;
        }
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }
        int maxLen = 1;
        for (int i = 0; i < nums.length; i++){
            if (!set.contains(nums[i] - 1)){
                int len = 1;
                int num = nums[i];
                while(set.contains(num + 1)){
                    len++;
                    num++;
                }
                if (len > maxLen){
                    maxLen = len;
                }
            }
        }
        return maxLen;
    }
}
