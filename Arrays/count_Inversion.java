class Solution {
    long cnt = 0;

    public long countInversions(int[] nums) {
        int low = 0;
        int high = nums.length - 1;

        cnt = 0;
        mergesort(nums, low, high);

        return cnt;
    }

    public void mergesort(int[] nums, int low, int high) {
        if (low >= high) return;

        int mid = (low + high) / 2;

        mergesort(nums, low, mid);
        mergesort(nums, mid + 1, high);

        merge(nums, low, mid, high);
    }

    public void merge(int[] nums, int low, int mid, int high) {
        int left = low;
        int right = mid + 1;
        int i = 0;

        int[] temp = new int[high - low + 1];

        while (left <= mid && right <= high) {
            if (nums[left] <= nums[right]) {
                temp[i] = nums[left];
                i++;
                left++;
            } 
            else {
                temp[i] = nums[right];

                cnt += mid - left + 1;

                i++;
                right++;
            }
        }

        while (left <= mid) {
            temp[i] = nums[left];
            i++;
            left++;
        }

        while (right <= high) {
            temp[i] = nums[right];
            i++;
            right++;
        }

        for (int j = 0; j < temp.length; j++) {
            nums[low + j] = temp[j];
        }
    }
}
