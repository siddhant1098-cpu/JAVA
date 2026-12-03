import java.util.Arrays;
import java.util.Scanner;

public class Multidimensional {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);


//        int[][] arr = {
//                {1, 2, 3, 4},
//                {5, 6},
//                {7, 8, 9}
//        };

        int[][] arr = new int[3][3];
        System.out.println(arr.length); //no. of rows

        //input
        for (int row = 0; row < arr.length; row++) {
            //for each column in every row
            for (int col = 0; col < arr[row].length; col++) { //arr[row].length fixes a row and give the number of columns in that row
                arr[row][col] = in.nextInt();
            }
        }

        //outoput
//        for (int row = 0; row < arr.length; row++) {
//            //for each column in every row
//            for (int col = 0; col < arr[row].length; col++) { //arr[row].length fixes a row and give the number of columns in that row
//                System.out.print(arr[row][col] + " ");
//            }
//            System.out.println();
//        }

        for (int row = 0; row < arr.length; row++) {

            System.out.println(Arrays.toString(arr[row]));
        }

//        System.out.println(Arrays.toString(arr[0]));
//        System.out.println(Arrays.toString(arr[1]));
//        System.out.println(Arrays.toString(arr[2]));



    }
}
