import java.util.Scanner;
public class AND {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
int age = sc.nextInt();
String citizenship =sc.next();

if(age>18 && citizenship == "Indian ")
{
    System.err.println("Person have eligibility to vote ");

}
else
{
System.err.println("Person don't have eligibility to vote");
}
    }
    
}
