public class Main{
    public static void main(String[] args) {
        int[] arr = {-18, -12, -4, 0, 1, 2, 3, 4, 15, 16, 18, 22, 45, 99};
        int target = 0;
        int ans = BinarySearch(arr, target);

        System.out.println("The number " + target + " was found at: " + ans);
    }

    //return the index
    static int BinarySearch(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;

        while (start<=end){
            //find the middle term
            // ind mid = (start+end)/2; //might be possible that (start+end) will exceed the liimit of integers
            int mid = (end-start)/2 + start;

            if (target< arr[mid]){
                end = mid-1;
            }
            else if(target > arr[mid]){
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