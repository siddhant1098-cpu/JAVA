package Assignments;

public class InfiniteArray {

    public static void main(String[] args) {

        int[] nums = {2, 3, 5, 6, 7, 8, 10, 11, 12, 15, 20, 23, 30};
        int target = 15;

        int ans = InfArrayBinarySearch(nums, target);
        System.out.println(ans);

    }

    static int InfArrayBinarySearch(int[] nums, int target) {
        int start = 0;
        int end = 1;

        while(!(target>=start && target<=end)) {
            start = end+1;
            end = end*2;
        }

        while (start<=end){
            //find the middle term
            // ind mid = (start+end)/2; //might be possible that (start+end) will exceed the liimit of integers
            int mid = (end-start)/2 + start;

            if (target< nums[mid]){
                end = mid-1;
            }
            else if(target > nums[mid]){
                start = mid + 1;
            }
            else{
                //ans found when target == arr[mid]
                return mid;
            }



        }

        return -(Integer.MAX_VALUE);

    }

}