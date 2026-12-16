public class recursion {

    public static void main(String[] args) {
        count(3);
    }

    static void count(int n){
        if(n==0){
            return;
        }
        System.out.print(n);
        count(n-1);
        System.out.print(n);
    }
}
