package Methods;

public class MethodLong {//    case1
    void method1 () {
        System.out.println("this is my first method for long");
    }
    void method2 ( int a, char c){
        System.out.println("Number: " + a + ", Character: " + c);
    }
    long method3(){
        return -9223372036854775808L;
    }
    long method4(int a,double b,float f){
        return 9223372036854775807L;
    }
    public static void main(String[] args) {
        MethodLong obj = new MethodLong();
        obj.method1();
        obj.method2( 10, 'a' );
        obj.method3();
        System.out.println(obj.method3());
        obj.method4( 12,2,122 );
        System.out.println(obj.method4(12,2,122));
    }

}
