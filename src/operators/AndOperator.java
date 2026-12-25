package operators;

public class AndOperator {
    /*public static void main(String[] args) {
        int a = 1, b = 2, c = 3;
        boolean res = (++a == 2) && (++b == 2) || (++c == 4) && (++a == 3);
        System.out.println(res + " | a=" + a + ", b=" + b + ", c=" + c);
    }*/
    public static void main(String[] args) {
        Boolean flag1 = true;
        Boolean flag2 = null;
        try {
            boolean res = flag1 && flag2;
            System.out.println("Result: " + res);
        } catch (NullPointerException e) {
            System.out.println("NPE caught during unboxing!");
        }
    }
}
