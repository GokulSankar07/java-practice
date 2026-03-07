//To find the number of digits in the given series of number
import java.util.Scanner;

public class Digits {
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int num= sc.nextInt();
int digit = 0;
while(num > 0)
{
num /= 10;
digit++; // Digit indicate the number of iteration i.e 
}
System.out.println(digit);
    }
    
}
