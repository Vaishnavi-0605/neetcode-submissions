class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        boolean found = false;
        for(int i = 0; i<nums.length; i++){
            if(set.contains(nums[i])){
                found = true;
            }
            else{
                set.add(nums[i]);
            }
        }
        return found;
    }
}