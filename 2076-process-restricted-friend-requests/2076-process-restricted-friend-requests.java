
class Solution {

    int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];

        // Initially, everyone is in their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in the same group
            if (pu == pv) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            // Check every restriction
            for (int[] r : restrictions) {

                int x = r[0];
                int y = r[1];

                int px = find(x);
                int py = find(y);

                // Would merging u and v violate restriction?
                if ((pu == px && pv == py) ||
                    (pu == py && pv == px)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {

                ans[i] = true;

                // Merge the two groups
                parent[pu] = pv;

            } else {

                ans[i] = false;
            }
        }

        return ans;
    }

    public int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }
}
