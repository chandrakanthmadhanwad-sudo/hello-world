package operators;

public class Complex1 {
    public static void main(String[] args) {
        int a = 1, b = 2, c = 3;
        boolean res = (++a == 2) && (++b == 2) || (++c == 4) && (++a == 3);
        System.out.println(res + " | a=" + a + ", b=" + b + ", c=" + c);
    }
}
