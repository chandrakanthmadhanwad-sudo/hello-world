package Methods;

public class MethodDouble {
    void method1 () {
        System.out.println("this is my first method for double");
    }
    void method2 ( int a, char c){
        System.out.println("Number: " + a + ", Character: " + c);
    }
    double method3(){
        return -123.123;
    }
    double method4(int a,double b,short s){
        return 127.1234;
    }
    public static void main(String[] args) {
        MethodDouble md = new MethodDouble();
        md.method1();
        md.method2( 10, 'a' );
        System.out.println(md.method3());
        System.out.println(md.method4(1212,2.22,(short)123));
    }
}
