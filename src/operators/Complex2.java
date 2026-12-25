package operators;

public class Complex2 {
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
