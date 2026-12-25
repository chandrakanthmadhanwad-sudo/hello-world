package Methods;

public class AddMethod {
    int a(int a, int b) {
        int c=a+b;
        System.out.println("addition"+c);
        AddMethod f = new  AddMethod();
        System.out.println(f.b(a,b));
        System.out.println(f.c(a,b));
        return 0;
    }
    int b(int a, int b) {
        int c=a*b;
        System.out.println("multiplication" +c);
        return 0;
    }
    int c(int a, int b) {
        int c=a-b;
        System.out.println("subration"+c);
        return 0;
    }
    public static void main(String[] args) {
        AddMethod f = new AddMethod();
        System.out.println(f.a(12,13));
    }

}
