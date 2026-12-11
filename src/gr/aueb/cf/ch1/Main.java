package gr.aueb.cf.ch1;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Coding Factory");

        //Javascript coming
        System.out.println("Welcome to JavaScript Programming.");
        System.out.println("Join us and learn Java in a fun way!");
        System.out.println("I am the best Programmer!");
    }

    public static int sub(int a, int b) {
        return a - b;
    }


    public static int add(int a, int b){
        return a + b;
    }

    public static int mult(int a, int b){
        return a * b;
    }

    public static int mod(int a, int b){
        if (b == 0) return 0;
        return a % b ;
    }

}
