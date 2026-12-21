class Solution {
    public int[] productExceptSelf(int[] nums) {
        int num_zero = 0;
        for (int i = 0; i < nums.length; i++){
            if (nums[i] == 0){
                num_zero ++;
            }
        }
        int[] res = new int[nums.length];
        if (num_zero >= 2){
            for (int i = 0; i < nums.length; i++){
                res[i] = 0;
            }
            return res;
        }
        int total = 1;
        if (num_zero == 1){
            int idx = 0;
            for (int i = 0; i < nums.length; i++){
                if (nums[i] != 0){
                    total *= nums[i];
                    res[i] = 0;
                }
                else{
                    idx = i;
                }
            }
            res[idx] = total;
            return res;
        }
        for (int i = 0; i < nums.length; i++){
            total *= nums[i];
        }
        for (int i = 0; i < nums.length; i++){
            res[i] = total / nums[i];
        }
        return res;
    }
}  
