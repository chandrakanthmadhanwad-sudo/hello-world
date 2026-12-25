package Methods;

public class MethodChar {
    void method1() {
        System.out.println("this is my first method for char");
    }
    void method2(int d, int c) {
        System.out.println("Number: " + d + ", age: " + c);
    }
    char method3() {
        System.out.println("this is my third method in char");
        return 123;
    }
    char Method4(int a, int b, int s) {
        int i=a+b+s;
        System.out.println("print the value double"+ i);
        return 123;
    }

    public static void main(String[] args) {
        MethodChar mc = new MethodChar();

        mc.method1();
        mc.method2(12, 123);
        System.out.println("Returned from method3: " + mc.method3());
        System.out.println("Returned from Method4: " + mc.Method4(12,12,12));
    }
}