class Solution {
    public void sortColors(int[] nums) {
        int low = 0; // Pointer for the next position of 0
        int mid = 0; // Current element under consideration
        int high = nums.length - 1; // Pointer for the next position of 2

        while (mid <= high) {
            switch (nums[mid]) {
                case 0:
                    int temp0 = nums[low];
                    nums[low] = nums[mid];
                    nums[mid] = temp0;
                    low++;
                    mid++;
                    break;
                case 1:
                    mid++;
                    break;
                case 2:
                    int temp2 = nums[mid];
                    nums[mid] = nums[high];
                    nums[high] = temp2;
                    high--;
                    break;
            }
        }
    }
}