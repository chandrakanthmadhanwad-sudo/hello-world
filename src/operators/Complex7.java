package operators;

public class Complex7 {
    static boolean update(int[] arr, boolean val) {
        arr[0] += 5;
        return val;
    }

    public static void main(String[] args) {
        int[] score = {10};
        boolean passed = false;
        // '&=' does NOT short-circuit even though 'passed' is already false
        passed &= update(score, true);
        System.out.println("passed=" + passed + ", score=" + score[0]);
    }
}
