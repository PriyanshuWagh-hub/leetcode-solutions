
class Solution {
    public int[] maxProductPair(int[] nums, int target) {

        int maxProduct = Integer.MIN_VALUE;
        int[] result = {-1, -1};

        for (int i = 0; i < nums.length; i++) {

            for (int j = 0; j < nums.length; j++) {

                if (i != j && nums[i]>nums[j] && nums[i] + nums[j] == target) {

                    int product = nums[i] * nums[j];

                    if (product > maxProduct) {
                        maxProduct = product;

                        result[0] = i;
                        result[1] = j;
                    }
                }
            }
        }

        return result;
    }
}
