package operators;

public class Increment {
   /* public static void main(String[] args) {
    int a=100;
    System.out.println(a++);
    System.out.println(a++);
    System.out.println(a);


        int a1=100;
        System.out.println(++a1);
        System.out.println(++a1);
        System.out.println(a1);*/



    public static void main(String[] args) {
        int a = 0;
        // '&' has higher precedence than '&&' and '||'
        boolean res = (a++ == 1) && (a++ == 1) & (a++ == 2) || (a++ == 1);
        System.out.println(res + " | a=" + a);





}
}
