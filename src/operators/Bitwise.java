package operators;

public class Bitwise {
    public static void main(String[] args){
        /*the bitwise is depended on the value of a given variable
        it means the bitwise will use their reminders*/

        int a=6;//110
        int b=7;//111
        /*the and bitwise is calculated the both values, and it will take the both '1' has been
        * calculated*/
        System.out.println(a&b);//110
        System.out.println(b&a);//110

        /*the or operator will take the value if one has one time */
        System.out.println(a|b);//111
        System.out.println(b|a);//111

        /*the gives one if only one operand have one other should be zero*/
        System.out.println(a^b);//001
        System.out.println(b^a);//001

    }
}
