public class OrderAgnostic {
    public static void main(String[] args) {
//        int [] arr = {3, 3, 3, 4, 56,67, 78, 99};
        int target = 43;
        int [] arr = {99, 98, 88, 76, 65, 43, 21, 12, 7};
        int ans = OrderAgnosticBinarySearch(arr, target);
        System.out.println(ans);
    }

    static int OrderAgnosticBinarySearch(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;

        //find whether the array is sorte din ascending o9r descending
        boolean isAsc = arr[start]<arr[end];

        while (start<=end){
            //find the middle term
            // ind mid = (start+end)/2; //might be possible that (start+end) will exceed the liimit of integers
            int mid = (end-start)/2 + start;

            if(arr[mid]==target){
                return mid;
            }

            if(isAsc) {
                if (target < arr[mid]) {
                    end = mid - 1;
                } else if (target > arr[mid]) {
                    start = mid + 1;
                }
            }
            else {
                if (target > arr[mid]) {
                    end = mid - 1;
                } else if (target < arr[mid]) {
                    start = mid + 1;
                }
            }

        }

        return -(Integer.MAX_VALUE);
    }
}
