public class RBSwithDuplicates {
    public static void main(String[] args) {
        int[] arr = {3, 4, 5, 6, 7, 0, 1, 2};
        int pivot = findpivot(arr);
        int FirstTry = search(arr, 1, 0, pivot);
        if(FirstTry != -1){
            System.out.println(FirstTry);
        }
        else {
            System.out.println((search(arr, 1, pivot, arr.length)));
        }
    }

    static int findpivot (int[] arr){
        int start = 0;
        int end = arr.length;
        int mid = 0;

        while(start<end){
            mid = (start+end)/2;
            if (arr[mid]>arr[mid+1]){
                return mid;
            }
            else{
                end = mid;
            }
        }
        return mid;

    }
    static int searchwithduplicates(int[] arr, int target, int start, int end){

        while (start<end){
            if(arr[start]==arr[mid]){
                start++;
                end--;
            }
            int mid = (start+end)/2;
            if(target<arr[mid]){
                end = mid-1;
            }
            else if(target>arr[mid]){
                start = mid+1;
            }
            else{
                return mid;
            }
        }
        return -1;
    }
}
