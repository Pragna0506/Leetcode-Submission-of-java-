class Solution {
    public void sortColors(int[] nums) {

        // Three pointers
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;

        // Continue until mid crosses high
        while (mid <= high) {

            // Case 1: If element is 0, move it to the left
            if (nums[mid] == 0) {

                // Swap nums[low] and nums[mid]
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;

                low++;
                mid++;
            }

            // Case 2: If element is 1, keep it in the middle
            else if (nums[mid] == 1) {
                mid++;
            }

            // Case 3: If element is 2, move it to the right
            else {

                // Swap nums[mid] and nums[high]
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;

                high--;

                // Do not increment mid here.
                // The swapped element must be checked.
            }
        }
    }
}