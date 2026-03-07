//To find the month name and number of days in a month by taking serial number of the month as input  

import java.util.Scanner;

public class switchCase2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
int month = sc.nextInt();

switch (month) {
    case 1:
        System.err.println("Jan");
        System.err.println("31days");
        break;
case 2:
System.err.println("Feb");
System.err.println("28days");

break;
case 3 :
System.err.println("Mar");
System.err.println("31days");
break;
case 4:
System.err.println("Apr");
System.err.println("30days");
break;
case 5:
System.err.println("May");
System.err.println("31days");
break;
case 6:
System.err.println("june");
System.err.println("30days");
    default:
        break;
}
    }
}
