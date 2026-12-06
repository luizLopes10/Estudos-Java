package Poo;

public class Exercicio03 {
    public static void main(String[] args) {
        int a = 5;
        int b = 3;

        System.out.println("a == b: "+(a==b));
        System.out.println("a != b: "+(a!=b));
        System.out.println("a > b: "+(a>b));
        System.out.println("a < b: "+(a<b));
        System.out.println("a >= b: "+(a>=b));
        System.out.println("a <= b: "+(a<=b));

        System.out.println("---");

        boolean cond1 = (a > b);
        boolean cond2 = (b > 10);

        System.out.println("cond1 && cond2: "+(cond1 && cond2));
        System.out.println("cond1 || cond2: "+(cond1 || cond2));
        System.out.println("!cond1      : "+(!cond1));
    }
    
}
