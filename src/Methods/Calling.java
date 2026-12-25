package Methods;

public class Calling {
    int a(int a, int b) {
        int c=a+b;
        System.out.println(c);
        Calling f = new Calling();
        f.b(a, b);
        f.c(a,b);
        return 0;
    }
    int b(int a, int b) {
        int c=a*b;
        System.out.println(c);
        return 0;
    }
    int c(int a, int b) {
        int c=a-b;
        System.out.println(c);
        return 0;
    }
    public static void main(String[] args) {
        Calling f = new Calling();
        f.a(12,13);
    }
}
