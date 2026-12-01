import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        System.out.print("Enter the number of terms that you want in your array: ");
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];


//        arr[0] = 23;
//        arr[1] = 45;
//        arr[2] = 54;
//        arr[3] = 63;
//        arr[4] = 72;

        // [23, 45, 54, 63, 72]
//        System.out.println(arr[3]);

        //input using for loops

        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }

        for (int j = 0; j < arr.length; j++) {
            System.out.println("Term number " + j + " is: " + arr[j]);
        }

        //foreach loop
        for (int num: arr) { //for every element in array print the element
            System.out.println(num + " ");//here num represents element of the array
        }

    }
}
