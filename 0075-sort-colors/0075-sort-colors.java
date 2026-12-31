class Solution {
    public void sortColors(int[] nums) {

        // dutch national flag algorithm 
        int n = nums.length;
        int low = 0;
        int mid = 0;
        int high = n - 1;
        int temp = 0;
        while (mid <= high) {
            if (nums[mid] == 0) {
                temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } 
            else {
                temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }

    }
}