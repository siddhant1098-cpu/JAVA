///**
// * // This is MountainArray's API interface.
// * // You should not implement it, or speculate about its implementation
// * interface MountainArray {
// *     public int get(int index) {}
// *     public int length() {}
// * }
// */
////leetcode
//
//class Solution {
//
//    public int findInMountainArray(int target, MountainArray mountainArr) {
//
//        int peak = peakIndexInMountainmountainArray(mountainArr);
//        int firstTry = orderAgnosticBS(mountainArr, target, 0, peak);
//        if (firstTry != -1) {
//            return firstTry;
//        }
//        // try to search in second half
//        return orderAgnosticBS(mountainArr, target, peak+1, mountainArr.length() - 1);
//    }
//
//    public int peakIndexInMountainmountainArray(MountainArray mountainArr) {
//        int start = 0;
//        int end = mountainArr.length() - 1;
//
//        while (start < end) {
//            int mid = start + (end - start) / 2;
//            if (mountainArr.get(mid) > mountainArr.get(mid+1)) {
//                // you are in dec part of mountainArray
//                // this may be the ans, but look at left
//                // this is why end != mid - 1
//                end = mid;
//            } else {
//                // you are in asc part of mountainArray
//                start = mid + 1; // because we know that mid+1 element > mid element
//            }
//        }
//        // in the end, start == end and pointing to the largest number because of the 2 checks above
//        // start and end are always trying to find max element in the above 2 checks
//        // hence, when they are pointing to just one element, that is the max one because that is what the checks say
//        // more elaboration: at every point of time for start and end, they have the best possible answer till that time
//        // and if we are saying that only one item is remaining, hence cuz of above line that is the best possible ans
//        return start; // or return end as both are =
//    }
//
//    static int orderAgnosticBS(MountainArray mountainArr, int target, int start, int end) {
//        // find whether the mountainArray is sorted in ascending or descending
//        boolean isAsc = mountainArr.get(start) < mountainArr.get(end);
//
//        while(start <= end) {
//            // find the middle element
////            int mid = (start + end) / 2; // might be possible that (start + end) exceeds the range of int in java
//            int mid = start + (end - start) / 2;
//
//            if (mountainArr.get(mid) == target) {
//                return mid;
//            }
//
//            if (isAsc) {
//                if (target < mountainArr.get(mid)) {
//                    end = mid - 1;
//                } else {
//                    start = mid + 1;
//                }
//            } else {
//                if (target > mountainArr.get(mid)) {
//                    end = mid - 1;
//                } else {
//                    start = mid + 1;
//                }
//            }
//        }
//        return -1;
//    }
//}