package ControlFlowStatement;

public class Model3 {
        public static void main(String[] args) {
            int n = 15;
            int i = 2;

            if (n > 1) {
                if (i <= Math.sqrt(n) && n % i == 0) {
                    System.out.println(n + " is not a prime number");
                } else {
                    i++; // i = 3
                    if (i <= Math.sqrt(n) && n % i == 0) {
                        System.out.println(n + " is not a prime number");
                    } else {
                        i += 2; // i = 5
                        if (i <= Math.sqrt(n) && n % i == 0) {
                            System.out.println(n + " is not a prime number");
                        } else {
                            i += 2; // i = 7
                            if (i <= Math.sqrt(n) && n % i == 0) {
                                System.out.println(n + " is not a prime number");
                            } else {
                                System.out.println(n + " is a prime number");
                            }
                        }
                    }
                }
            } else {
                System.out.println(n + " is not a prime number");
            }
        }
    }

