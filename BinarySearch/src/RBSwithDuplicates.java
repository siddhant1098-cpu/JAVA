public class RBSwithDuplicates{
    public static void main(String[] args) {
        int[] nums = {3, 4, 5, 6, 7, 8, 1, 2, 3, 3, 3};
        int target = 9;
        System.out.println(search(nums, target));
    }

    static boolean search(int[] arr, int target){
        int start = 0;
        int end = arr.length-1;

        while(start<=end){
            int mid = start + ((end-start)/2);
            if(arr[mid] == target){
                return true;
            }
            if(arr[start]==arr[mid] && arr[mid]==arr[end]){
                start++;
                end--;
                continue;//this will skip this iteration and continue for next iteration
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
        return false;
    }
}