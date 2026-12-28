package ControlFlowStatement;

public class Model4 {
    public static void main(String[] args) {
        int n = 15;
        if(n<=1){
            System.out.println(n + " is not a prime number");
        } else if (n==0) {
            System.out.println(n + " is not a prime number");
        }else if (n%2==0){
            System.out.println(n + " is not a prime number");
        }else {
            System.out.println(n + " is a prime number");
        }

    }
}