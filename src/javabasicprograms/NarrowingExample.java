package javabasicprograms;

public class NarrowingExample {
    public static void main(String[] args) {
        //int double
        //byte int
        int large =256;
        short shortt =(short) large;
        byte smaller = (byte) shortt;
        System.out.println("value of variable smaller "+smaller); //
//        short shortt =(short) large;
        System.out.println("value of variable shortt "+shortt); //
    }
}
