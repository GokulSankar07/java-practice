//Switch statement checks every case and stop when it find the suitable condition

import java.util.Scanner;
public class SwitchCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String weather= sc.next();
switch (weather)
{
    case  "Rainy" :
    System.out.println("Take an umbrelle");
    break;
    case "Sunny" :
    System.err.println("Wear Sunglasses");
    break;
    default:
    System.err.println("Chech the weather forecast");
}
    }
}
