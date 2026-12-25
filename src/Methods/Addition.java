package Methods;

public class Addition {
    void abc(){
        System.out.println("hi adding");
    }
    int abcd(){
        System.out.println("hello adding");
        Addition a = new Addition();
        a.abc();
        return 123;
    }

    public static void main(String[] args) {
        Addition a = new Addition();
//        a.abc();
        a.abcd();
//        System.out.println("return value"+ a.abcd());
    }
}
