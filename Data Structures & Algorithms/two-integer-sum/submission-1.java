class Solution {
    public int[] twoSum(int[] nums, int target) {
        //Solution 1 - Loop
        // Tc - O(n2)
        //Sc - O(1)

        for(int i = 0; i<nums.length; i++){
            for(int j = 1; j<nums.length; j++){
                int sum = nums[i] + nums[j];

                if(sum == target && i!=j){
                    return new int []{i,j};
                }
            }
        }
        return new int[]{};
    }
}
