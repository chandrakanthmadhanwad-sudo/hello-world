package operators;

public class Complex6 {
    public static void main(String[] args) {
        boolean a = true, b = false, c = true;
        boolean res = !(a ^ b) ^ !(b ^ c);
        System.out.println("res: " + res);
    }
}
