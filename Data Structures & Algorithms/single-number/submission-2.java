class Solution {
    public int singleNumber(int[] nums) {

        java.util.Set<Integer> numSet = new java.util.HashSet<>();

        for (int i : nums) {
            if (!numSet.contains(i)) {
                numSet.add(i);
            }
            else {
                numSet.remove(i);
            }
        }

        for (int num : numSet) {
            return num;
        }

        return 0;
    }
}