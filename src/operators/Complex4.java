package operators;

public class Complex4 {
    public static void main(String[] args) {
        int a = 1;
        // '&' has higher precedence than '&&' and '||'
        boolean res = (a++ == 1) && ((a++ == 1) & (a++ == 2)) || (a++ == 1);
        System.out.println(res + " | a=" + a);
    }
}


