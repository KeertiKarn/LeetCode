class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        int[] current = nums.clone(); // Handles k == 0 safely without mutating input

        while (k > 0) {
            int[] next = new int[n];
            for (int i = 0; i < n; i++) {
                next[i] = current[i];
                if (i > 0 && current[i] > current[i - 1]) {
                    next[i]++;
                }
                if (i < n - 1 && current[i] <= current[i + 1]) {
                    next[i]--;
                }
            }
            // Advance the simulation state to the next step
            current = next;
            k--;
        }

        return current;
    }
}
