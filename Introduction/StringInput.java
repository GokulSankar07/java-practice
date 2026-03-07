import java.util.Scanner;

public class StringInput {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
String str = sc.nextLine();
System.out.println(str);

boolean bool = sc.nextBoolean();
System.out.println(bool);

char c = sc.next().charAt(0);
System.out.println(c);
}
}
