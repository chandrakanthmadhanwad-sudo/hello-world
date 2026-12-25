package operators;

public class Complex3 {
    public static void main(String[] args) {
        int x = 10, y = 20;
        String outcome = (x > 5 && y < 15) ? "Case 1"
                : (x == 10 || ++y > 20) ? (y == 20 ? "Case 2A" : "Case 2B")
                : "Case 3";
        System.out.println(outcome + " | y=" + y);
    }
}
