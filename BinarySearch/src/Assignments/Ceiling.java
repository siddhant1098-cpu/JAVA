package Assignments;

//Q.1 Find ceiling of a number

public class Ceiling {
    public static void main(String[] args) {
        int[] arr = {-18, -12, -4, 0, 2, 3, 4, 15, 16, 18, 22, 89};
        int target = 17;
        int ans = Ceiling(arr, target);
        System.out.println(ans);
    }

    static int Ceiling(int[] arr, int target){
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

        return start;

    }
}
