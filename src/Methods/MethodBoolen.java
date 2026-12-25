package Methods;

public class MethodBoolen {
    void method1 () {
        System.out.println("this is my first method for boolen");
    }
    void method2 ( int a, char c){
        System.out.println("if true " +a );
        System.out.println("if false " +c);
    }
    boolean method3(){
        return true;
    }
    long method4(int a,int b,int s){
        int d=a+b+s;
        System.out.println(d);
        return 25L;
    }

    public static void main(String[] args) {
        MethodBoolen mb = new MethodBoolen();
        mb.method1();
        mb.method2( 10, 'a' );
        mb.method3();
        System.out.println(mb.method3());
        System.out.println(mb.method4(12,2,122));

    }
}
