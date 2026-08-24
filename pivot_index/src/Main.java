import java.util.Arrays;

public class Main {

    // Class chứa thuật toán
    static class Solution {
        public int pivotIndex(int[] nums) {
            int totalSum = 0;
            int leftSum = 0;

            for (int num : nums) {
                totalSum += num;
            }

            for (int i = 0; i < nums.length; i++) {
                if (leftSum == totalSum - leftSum - nums[i]) {
                    return i;
                }
                leftSum += nums[i];
            }

            return -1;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // Test Case 1: Có pivot ở giữa (chỉ số 3)
        int[] nums1 = {1, 7, 3, 6, 5, 6};
        System.out.println("Mảng: " + Arrays.toString(nums1));
        System.out.println("Pivot Index: " + solution.pivotIndex(nums1)); // Kỳ vọng: 3

        System.out.println("-------------------------");

        // Test Case 2: Không có pivot
        int[] nums2 = {1, 2, 3};
        System.out.println("Mảng: " + Arrays.toString(nums2));
        System.out.println("Pivot Index: " + solution.pivotIndex(nums2)); // Kỳ vọng: -1

        System.out.println("-------------------------");

        // Test Case 3: Pivot nằm ở vị trí đầu tiên (chỉ số 0)
        int[] nums3 = {2, 1, -1};
        System.out.println("Mảng: " + Arrays.toString(nums3));
        System.out.println("Pivot Index: " + solution.pivotIndex(nums3)); // Kỳ vọng: 0
    }
}