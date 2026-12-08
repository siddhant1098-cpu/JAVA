public class MaxItem {
    public static void main(String[] args) {
        int[] arr = {1, 3, 23, 9, 18, 10, 14};
        System.out.println("The largest element in array is: "+max(arr));
        System.out.println(maxRange(arr,3, 6 ));
    }

    static int max(int[] arr){
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }

    static int maxRange(int[] arr, int start, int stop){
        int max = arr[start];
        for (int i = start; i <= stop; i++) {
            if (arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }

}
