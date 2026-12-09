public class FindNum {
    public static void main(String[] args) {
        int[] arr = {18, 12, -7, 3, 14, 28};
        System.out.println(min(arr));
        System.out.println(max(arr));
    }

    static int min(int[] arr){
        int min = arr[0];

        for(int a: arr){
            if(a<min){
                min = a;
            }
        }
        return min;
    }

    static int max(int[] arr){
        int max = 0;

        for(int a: arr){
            if(a>max) {
                max = a;
            }
        }

        return max;
    }
}
