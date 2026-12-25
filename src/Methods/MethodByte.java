package Methods;

public class MethodByte {
    void method1 () {
        System.out.println("this is my first method for byte");
    }
    void method2 ( int a, char c){
        System.out.println("Number: " + a + ", Character: " + c);
    }
    byte method3(){
        return -128;
    }
    byte method4(int a,double b,int s){
        return 127;
    }
    public static void main(String[] args){
        MethodByte mb = new MethodByte();
        mb.method1();
        mb.method2( 123,'c');
        System.out.println(mb.method3());
        System.out.println(mb.method4(1,2.22,12));
    }

}
