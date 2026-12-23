package Assignments;

public class PeakIndex {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 5, 6, 7, 8, 9, 4, 3, 2};

        int ans = peakindex(arr);
        System.out.println(ans);

    }

    static int peakindex(int[] arr){
        int start = 0;
        int end = arr.length-1;

        while(!(end==start)){
            int mid = (start + end) /2;
            if(arr[mid]>arr[mid+1]){
                end = mid;
            }
            else if(arr[mid] < arr [mid+1]){
                start = mid+1;
            }
        }

        return start;
    }
}
