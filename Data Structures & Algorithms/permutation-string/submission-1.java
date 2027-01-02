class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()){
            return false;
        }
        int[] target = new int[26];
        int[] nums = new int[26];
        int left = 0;
        for (int i = 0; i < s1.length(); i++){
            target[s1.charAt(i) - 'a']++;
            nums[s2.charAt(i) - 'a']++;
        }
        int matches = 0;
        for (int i = 0; i < 26; i++){
            if (target[i] == nums[i]){
                matches++;
            }
        }
        if (matches == 26){
            return true;
        }
        for (int i = s1.length(); i < s2.length(); i++){
            int out = s2.charAt(left) - 'a';
            if (nums[out] == target[out]){
                matches--;
            }
            nums[out]--;
            if (nums[out] == target[out]){
                matches++;
            }

            int in = s2.charAt(i) - 'a';
            if (nums[in] == target[in]){
                matches --;
            }
            nums[in] ++;
            if (nums[in] == target[in]){
                matches++;
            }

            left++;
            if (matches == 26){
                return true;
            }
        }
        return false;
    }
}
