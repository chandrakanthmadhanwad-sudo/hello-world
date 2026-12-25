package operators;

public class Bolean {
    /*static boolean update(int[] arr, boolean val) {
        arr[0] += 5;
        return val;
    }

    public static void main(String[] args) {
        int[] score = {10};
        boolean passed = true;
        // '&=' does NOT short-circuit even though 'passed' is already false
        passed &= update(score, true);
        System.out.println("passed=" + passed + ", score=" + score[0]);
    }*/
    public static void main(String[] args) {
        int x = 3, y = 4, z = 5;
        // Order: '+' -> '<' -> '==' -> '^' -> '&&' -> '||'
        boolean res = x + y < z || x == 3 ^ y > z && z != 5;
        System.out.println("res: " + res);

}}
