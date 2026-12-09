//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] nums = {23, 45, 1, 2, 8, 19, -3, 16, -11, 28};
        int target = 45;
        int ans = linearSearch(nums, target);
        System.out.println(ans);
        System.out.println(linearSearchElement(nums, target));
    }
    //search in the array: return the index if item found
    //otherwise if item not found return -1

    static int linearSearch(int[] arr, int target){
        if(arr.length==0){
            return -1;
        }

        //run for loop
        for (int index = 0; index < arr.length; index++) {
            //check for element at every index if it is = target
            int element  = arr[index];
            if (element == target){
                return index;
            }
        }

        //returning
        return -1;
    }

    static int linearSearchElement(int[] arr, int target){
        if(arr.length==0){
            return -1;
        }

        //run for loop
        for(int element: arr){
            if(element == target){
                return element;
            }
        }

        //returning
        return Integer.MAX_VALUE;
    }
}