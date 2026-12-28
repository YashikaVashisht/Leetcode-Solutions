class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark coverage using difference array
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        boolean[] vis = new boolean[n];
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += diff[i];
            vis[i] = sum > 0;
        }

        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                int k = Math.min(n - 1, i + 1);

                count++;

                vis[k] = true;
                if (k - 1 >= 0) vis[k - 1] = true;
                if (k + 1 < n) vis[k + 1] = true;
            }
        }

        for (int i = 0; i < n; i++) {
            if (!vis[i]) return -1;
        }

        return count;
    }
}