import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number :");
        int n = sc.nextInt();
        int answer = factorial(n);
        System.out.println(answer);
    }
     static int factorial(int n){
        if (n == 1){
            return 1;
        }
        return n*factorial(n-1);
    }
}
