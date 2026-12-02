import java.lang.reflect.Array;
import java.util.Arrays;

public class PassinginFunction {
    public static void main(String[] args) {
        int[] nums = {2, 3, 5, 11};
        System.out.println(Arrays.toString(nums));
        change(nums);
        System.out.println(Arrays.toString(nums));

    }

    static void change(int[] arr){
        arr[0] = 100;
    }
}
