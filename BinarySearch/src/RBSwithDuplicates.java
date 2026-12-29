public class RBSwithDuplicates {
    public static void main(String[] args) {
        int[] arr = {3, 4, 4, 5, 6, 7, 0, 1, 1, 2, 2};
        int target = 3;
        System.out.println(search(arr, target)); // Output: 4
    }

    static int search(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int pivot = findPivot(arr);

        // Fix 4: If no pivot exists, array isn't rotated -> run one normal binary search
        if (pivot == -1) {
            return binarySearch(arr, target, 0, arr.length - 1);
        }

        // Check pivot directly
        if (arr[pivot] == target) {
            return pivot;
        }

        // Only one binary search needed: compare target against arr[0]
        // Fix 1 & 3: Use arr.length - 1 and exclude pivot from both halves
        if (target >= arr[0]) {
            return binarySearch(arr, target, 0, pivot - 1);
        }
        return binarySearch(arr, target, pivot + 1, arr.length - 1);
    }

    static int findPivot(int[] arr) {
        int start = 0;
        int end = arr.length - 1; // Fix 1: last valid index, not arr.length

        while (start < end) {
            int mid = start + (end - start) / 2;

            // Case 1: mid is the pivot
            if (mid < end && arr[mid] > arr[mid + 1]) {
                return mid;
            }
            // Case 2: mid - 1 is the pivot
            if (mid > start && arr[mid] < arr[mid - 1]) {
                return mid - 1;
            }

            // Case 3: Duplicate boundaries -> check for pivot before skipping
            if (arr[mid] == arr[start] && arr[mid] == arr[end]) {
                // Fix 5: Guard start + 1 and end - 1 bounds
                if (start < end && arr[start] > arr[start + 1]) {
                    return start;
                }
                start++;

                if (end > start && arr[end] < arr[end - 1]) {
                    return end - 1;
                }
                end--;
            }
            // Case 4: Left side is sorted, so pivot lies in the right half
            else if (arr[start] < arr[mid] || (arr[start] == arr[mid] && arr[mid] > arr[end])) {
                start = mid + 1;
            }
            // Case 5: Pivot lies in the left half
            else {
                end = mid - 1;
            }
        }
        return -1; // Fix 4: No rotation pivot found
    }

    static int binarySearch(int[] arr, int target, int start, int end) {
        // Fix 2: <= so the final remaining element (start == end) is checked
        while (start <= end) {
            int mid = start + (end - start) / 2; // Fix 6: avoid overflow

            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}