package Methods;

public class MethodFloat {
    void method1 ()
    {
        System.out.println("this is my first method for flot");
    }
    void method2 ( int a, char c)
    {
        System.out.println("Number: " + a + ", Character: " + c);
    }
    float method3()
    {
        return 4/2F;
    }
    float method4(int a,double b,float f)
    {
        return 3/2F;
    }
    public static void main(String[] args){
        MethodFloat mf = new MethodFloat();
        mf.method1();
        mf.method2( 10, 'a' );
        System.out.println(mf.method3());
        System.out.println(mf.method4(122,111.22,(float)2.3));
    }
}
