//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static int sumAll(int n){
        if (n == 1) {
            return 1;
        }
        return n + sumAll(n-1 );
    }


    public static int factorial(int n){
        if (n == 1) {
            return 1;
        }
        return n*factorial(n-1);
    }

    public static int fibonacci(int n ){

        if (n <= 1) {
            return n;
        }
        return fibonacci(n-1) + fibonacci(n-2);

    }


    // MAIN CLASS
    public static void main(String[] args) {

        System.out.println( sumAll(5) );

        System.out.println( factorial(30) );

        System.out.println( fibonacci(13 ));
    }
}