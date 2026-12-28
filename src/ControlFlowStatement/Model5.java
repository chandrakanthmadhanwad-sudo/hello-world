package ControlFlowStatement;

public class Model5 {
    public static void main(String[] args) {
        int num = 7;
        if (num <= 1) {
            System.out.println("Not a Prime Number");
        }
        else if (num == 2 || num == 3 ) {
            System.out.println("Prime Number");
        }
        else if (num % 2 == 0 || num % 3 == 0) {
            System.out.println("Not a Prime Number");
        }
        else {
            System.out.println("Prime Number");
        }

    }
}
