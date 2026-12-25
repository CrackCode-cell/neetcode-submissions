class Solution {
    public boolean isHappy(int n) {

        java.util.Set<Integer> numSet = new java.util.HashSet<>();

        while (n != 1) {

            if (numSet.contains(n)) {
                return false;
            }

            numSet.add(n);

            int sum = 0;

            while (n > 0) {
                int digit = n % 10;
                sum += digit * digit;
                n = n / 10;
            }

            n = sum;
        }

        return true;
    }
}