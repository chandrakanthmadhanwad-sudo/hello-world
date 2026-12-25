package Methods;

public class MethodInt{
        void method1 ()
        {
            System.out.println("this is my first method for int");
        }
        void method2 ( int a, int b){
            int c=a+b;
            System.out.println(//"Number: " + a + ",
                    " Character: " + c);
        }
    int method3()
    {
            return -2147483648;
    }
    int method4(int a,double b,long f){
            long d=a+(long)b+f;
            System.out.println(d);
            return 2147483647;
    }
    public static void main(String[] args) {
        MethodInt mi = new MethodInt();
        mi.method1();
        mi.method2(12, 1223);
        System.out.println(mi.method3());
        System.out.println(mi.method4(122, 12.22, 21));
    }
}