package ControlFlowStatement;

public class Practice {
    public static void main(String[] args) {
        int a=10;
        int b=40;
        int c=30;
        if(a>b&&a>c) {
            System.out.println("a is bigger"+a);
        } else if(b>a&&b>c) {
                System.out.println("b is bigger"+b);
        }else{
            System.out.println("c is bigger"+c);
        }


    }
}
