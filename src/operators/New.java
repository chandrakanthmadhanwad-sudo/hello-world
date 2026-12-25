package operators;

import java.util.function.BooleanSupplier;

public class New {
   /* public static void main(String[] args){
        int a = 10, b = 0;
        if (b == 0 || (a / b > 2)) {
            System.out.println("Safe execution");
        } else {
            System.out.println("Unsafe execution");
        }
    }*/
   /*static boolean check(String name, boolean val) {
       System.out.print(name + " ");
       return val;
   }*/

    public static void main(String[] args) {
        int[] count = {0};
        BooleanSupplier step1 = () -> { count[0]++; return false; };
        BooleanSupplier step2 = () -> { count[0]++; return true; };

        boolean res = step1.getAsBoolean() && step2.getAsBoolean() || step2.getAsBoolean();
        System.out.println("res=" + res + ", calls=" + count[0]);
    }
}
