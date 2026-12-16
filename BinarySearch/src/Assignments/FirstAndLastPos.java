package Assignments;

public class FirstAndLastPos {
    public static void main(String[] args) {
        int[] nums = {5, 7, 7, 7, 7, 8, 8, 10};
        int target = 7;

        System.out.println(searchRange(nums, target).toString());
    }

    static int[] searchRange (int[] nums, int target){

        int[] ans = {-1, -1};
        //check for first occurrence if target first
        int start = search(nums, target, true );
        int end = search(nums, target, false);

        ans[0] = start;
        ans[1] = end;

        System.out.println(ans[0]);
        System.out.println(ans[1]);
        return ans;

    }

        //this function just reutns the index value of target
    static int search(int[] nums, int target, boolean findStartIndex){

        int ans = -1;
        int start = 0;
        int end = nums.length - 1;
        while (start<=end) {
            //find the middle term
            // ind mid = (start+end)/2; //might be possible that (start+end) will exceed the liimit of integers
            int mid = (end - start) / 2 + start;

            if (target < nums[mid]) {
                end = mid - 1;
            } else if (target > nums[mid]) {
                start = mid + 1;
            } else {
                //potential ans found when target == arr[mid]
                ans = mid;
                if (findStartIndex) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }

        }
            return ans;
    }

}
