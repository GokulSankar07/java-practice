import java.util.Scanner;
public class Arithmetic{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
int a =sc.nextInt();
int b =sc.nextInt();

System.out.println(a+b);

System.out.println(a*b);

System.out.println(a-b);

System.out.println(a/b);

//unary operator

int c=3;
c++; 
++c;
System.out.println(c++);
System.out.println(++c);
//relational operator

int x=10;
int y=20;

System.out.println(x < y);
System.out.println(x == y); 
System.out.println(x != y);

//Logical operator


    }
}