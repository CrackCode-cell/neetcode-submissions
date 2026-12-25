class Solution {
    public int[] twoSum(int[] nums, int target) {

        java.util.Map<Integer, Integer> map = new java.util.HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int difference = target - nums[i];

            if (map.containsKey(difference)) {
                return new int[] {map.get(difference), i};
            }

            map.put(nums[i], i);
        }

        return new int[] {};
    }
}