public class EvenDigits {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 66, 77, 86, 43, 23};
        System.out.println(findNumbers(arr));
    }

    static int findNumbers(int[] nums){
        int count = 0;

        for (int num: nums){
            if(even(num)){
                count++;
            }
        }

        return count;
    }
//
//    //function to check whether a number contains even number of digits or not
//    static boolean even(int num){
//
//        int digitscount = 0;
//        while(num>0){
//            digitscount++;
//            num = num/10;
//
//        }
//
//        return (digitscount%2==0);
//    }


    static int digits(int num){

        return (int)((Math.log10(num))+1);
    }

    static boolean even(int num){
        return ((digits(num)%2)==0);
    }
}
