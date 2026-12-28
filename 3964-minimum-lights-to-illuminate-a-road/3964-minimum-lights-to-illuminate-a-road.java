class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Mark coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Find illuminated positions
        boolean[] covered = new boolean[n];
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += diff[i];
            covered[i] = sum > 0;
        }

        // Step 3: Greedily install additional bulbs
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!covered[i]) {
                count++;

                int pos = Math.min(i + 1, n - 1);

                int left = Math.max(0, pos - 1);
                int right = Math.min(n - 1, pos + 1);

                for (int j = left; j <= right; j++) {
                    covered[j] = true;
                }
            }
        }

        return count;
    }
}