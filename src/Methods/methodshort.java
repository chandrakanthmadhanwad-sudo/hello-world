package Methods;

public class methodshort {
    void method1 () {
        System.out.println("this is my first method short");
    }
    void method2 ( int a, char c){
        System.out.println("Number: " + a + ", Character: " + c);
    }
    short method3(){
        return 32767;
    }
    short method4(int a,double b,float f){
        return -32768;
    }
    public static void main(String[] args) {
        methodshort obj = new methodshort();
        obj.method1();
        obj.method2( 10, 'c' );
        obj.method3();
        obj.method4( 12,2,132 );
    }

}
