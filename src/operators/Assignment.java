package operators;

public class Assignment {
    public static void main(String[] args) {
        //assigning a value
/*        compound sine
        a+= value increase and set by default value
        a-= value decrease and set by default value
        a*= value multiply and set by default value
        a/= value divide and set by default value
        a%= value reminder and set by default value  */
        int a=100;
        a+=100;
        System.out.println(a);
        a+=100;
        System.out.println(a);


        int a1=100;
        a1-=50;
        System.out.println(a1);
        a1-=25;
        System.out.println(a1);


        int a2=100;
        a2*=100;
        System.out.println(a2);
        a2*=10;
        System.out.println(a2);

        float a3=100;
        a3/=100;
        System.out.println(a3);
        a3/=2;
        System.out.println(a3);

        int a4=100;
        a4%=30;
        System.out.println(a4);
        a4%=3;
        System.out.println(a4);
    }
}
