import java.util.Scanner;
import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //syntax
        ArrayList <Integer> list = new ArrayList<>(10);

        list.add(67);
        list.add(234);
        list.add(1234);
        list.add(234);
        list.add(329);
        list.add(356);
        list.add(567);
        list.add(76);
        list.add(34);
        list.add(776);
        list.add(4356);
        list.add(3465);
        list.add(456);
        list.add(8756);

        System.out.println(list.contains(234));

        System.out.println(list);

        list.set(0, 99);

        list.remove(7);

        System.out.println(list);
    
        //input
        for (int i = 0; i < 5 ; i++) {

            list.add(in.nextInt());
        }


        //output

        System.out.println(list);

        for (int i = 0; i < 18; i++) {
            System.out.println(list.get(i));//pass index here, list[index] syntax will not work here
        }

    }
}
