
import java.util.Scanner;

//To read a stream of numbers till a negative number then print their sum
public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum =0;
        int num;
        num = sc.nextInt();
        do
        {

sum += num;
        } while(num >= 0);
System.out.println("sum ="+sum);
    }
}
