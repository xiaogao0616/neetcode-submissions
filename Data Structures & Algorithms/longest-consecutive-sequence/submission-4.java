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
        for (int num : set){
            if (!set.contains(num - 1)){
                int len = 1;
                int temp = num;
                while(set.contains(temp + 1)){
                    len++;
                    temp++;
                }
                if (len > maxLen){
                    maxLen = len;
                }
            }
        }
        return maxLen;
    }
}
