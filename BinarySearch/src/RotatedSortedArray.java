public class RotatedSortedArray{
    public static void main(String[] args) {
        int[] nums = {3, 4, 5, 6, 7, 8, 1, 2, 3, 3, 3};
        int target = 3;
        int ans = search(nums, target);
        System.out.println(ans);
    }

    static int search(int[] arr, int target){
        int start = 0;
        int end = arr.length-1;

        while(start<=end){
            int mid = start + ((end-start)/2);
            if(arr[mid] == target){
                return mid;
            }
            if(arr[start]<= arr[mid]){//then that part is sorted
                if(target>=arr[start] && target<=arr[mid]){
                    end = mid-1;
                }
                else{
                    start = mid+1;
                }
            }
            else{
                if(target>=arr[mid] && target<=arr[end]){
                    start = mid+1;
                }
                else{
                    end = mid-1;
                }
            }
        }
        return -1;
    }
}