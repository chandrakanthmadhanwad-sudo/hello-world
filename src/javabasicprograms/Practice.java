package javabasicprograms;

public class Practice {
        void Case(){
            System.out.println("this is a name");
        }
        void Case1(int a,char s){
            System.out.println("chandu" +s +"age" +a);
        }
        public static void main(String[] args){
            Practice obj=new Practice();
            obj.Case();
//            char chandu = 0;
            char i=0;
            obj.Case1(23,i);
        }

}