class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()){
            return false;
        }
        int[] target = new int[26];
        for (int i = 0; i < s1.length(); i++){
            target[s1.charAt(i) - 'a']++;
        }
        int left = 0;
        int[] nums = new int[26];
        for (int i = 0; i < s1.length(); i++){
            nums[s2.charAt(i) - 'a']++;
        }
        if (Arrays.equals(target, nums)){
            return true;
        }
        for (int right = s1.length(); right < s2.length(); right++){
            nums[s2.charAt(left) - 'a']--;
            nums[s2.charAt(right) - 'a']++;
            left++;
            if (Arrays.equals(target, nums)){
                return true;
            }
        }
        return false;
    }
}
