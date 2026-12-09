public class SearchInRange {
    public static void main(String[] args) {
        int[] nums = {23, 45, 1, 2, 8, 19, -3, 16, -11, 28};
        int target = -11;
        int ans = linearSearch(nums, target, 0, 4);
        System.out.println(ans);
    }

    static int linearSearch(int[] arr, int target, int start, int end){
        if(arr.length==0){
            return -1;
        }

        //run for loop
        for (int index = start; index <= end; index++) {
            //check for element at every index if it is = target
            int element  = arr[index];
            if (element == target){
                return index;
            }
        }

        //returning
        return -1;
    }
}
