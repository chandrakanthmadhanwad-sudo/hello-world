package Loops;

public class NestedWhile {
    public static void main(String[] args) {
      int i=1;
      while(i<=4){
         System.out.println("hello java " +i);
         int j=1;
         while(j<=2){
             System.out.println("this is java "+j);
             j++;
         }
         i++;
      }
    }
}
