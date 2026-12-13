class Solution {
    public void nextPermutation(int[] nums) {
        int index = -1;
        int n = nums.length;

        // 1. Find pivot (Correct!)
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                index = i;
                break;
            }
        }

        // 2. Single swap between nums[index] and nums[j] (Fixed!)
        if (index != -1) {
            for (int j = n - 1; j > index; j--) {
                if (nums[j] > nums[index]) {
                    int temp = nums[index];
                    nums[index] = nums[j];
                    nums[j] = temp;
                    break;
                }
            }
        }

        // 3. Reverse only from (index + 1) to the end (Fixed!)
        int l1 = index + 1;
        int r1 = n - 1;
        while (l1 < r1) {
            int temp = nums[l1];
            nums[l1] = nums[r1];
            nums[r1] = temp;
            l1++;
            r1--;
        }
    }
}