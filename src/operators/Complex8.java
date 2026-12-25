package operators;

public class Complex8 {
    public static void main(String[] args) {
        int x = 3, y = 4, z = 5;
        // Order: '+' -> '<' -> '==' -> '^' -> '&&' -> '||'
        boolean res = x + y < z || x == 3 ^ y > z && z != 5;
        System.out.println("res: " + res);
    }
}
