package operators;

public class Logical {
    public static void main(String[] args){
        boolean a=true;
        boolean b=false;
        System.out.println(a && b);//return true when both operands are true
        System.out.println(b&& a);//
        System.out.println(a||b);// return true if one operand is true
        System.out.println(b||a);
        System.out.println(!a); //Reverses the boolean value of a single operand.
        System.out.println(!b);
    }
}
