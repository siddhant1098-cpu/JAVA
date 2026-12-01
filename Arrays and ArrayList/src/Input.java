import java.util.Arrays;
import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
//        System.out.print("Enter the number of terms that you want in your array: ");
        Scanner in = new Scanner(System.in);
//        int n = in.nextInt();
//        int[] arr = new int[n];


//        arr[0] = 23;
//        arr[1] = 45;
//        arr[2] = 54;
//        arr[3] = 63;
//        arr[4] = 72;

        // [23, 45, 54, 63, 72]
//        System.out.println(arr[3]);

        //input using for loops
//
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = in.nextInt();
//        }

        //printing using toString() method from Array class
//        System.out.println(Arrays.toString(arr));


//       //printing using for loop
//        for (int j = 0; j < arr.length; j++) {
//            System.out.println("Term number " + j + " is: " + arr[j]);
//        }

        //printing using foreach loop
//        for (int num: arr) { //for every element in array print the element
//            System.out.println(num + " ");//here num represents element of the array
//        }

        //array of objects
        String[] str = new String[4];
        for (int i = 0; i < str.length; i++){
            str[i] = in.next();
        }

        System.out.println(Arrays.toString(str));

        //modify
        str[1] = "Kunal";

        System.out.println(Arrays.toString(str));


    }
}
