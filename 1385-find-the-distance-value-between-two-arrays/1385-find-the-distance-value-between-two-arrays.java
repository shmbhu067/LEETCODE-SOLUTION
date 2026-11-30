import java.util.Arrays;

class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        Arrays.sort(arr2);
        int count = 0;

        for (int x : arr1) {
            if (isFar(arr2, x - d, x + d)) {
                count++;
            }
        }
        return count;
    }

    private boolean isFar(int[] arr, int lowBound, int highBound) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] >= lowBound && arr[mid] <= highBound) {
                return false;
            } else if (arr[mid] < lowBound) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return true;
    }
}