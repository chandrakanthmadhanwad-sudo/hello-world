package operators;

import java.util.function.BooleanSupplier;

public class Complex5 {
    public static void main(String[] args) {
    int[] count = {0};
    BooleanSupplier step1 = () -> { count[0]++; return false; };
    BooleanSupplier step2 = () -> { count[0]++; return true; };

    boolean res = step1.getAsBoolean() && step2.getAsBoolean() || step2.getAsBoolean();
    System.out.println("res=" + res + ", calls=" + count[0]);
}
}
