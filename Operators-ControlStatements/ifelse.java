import java.util.Scanner;
public class ifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mark= sc.nextInt();

        if(mark < 40)
        {
            System.out.println("Fail");
        }
            else if (mark > 40)
        {
            System.out.println("Pass");
        }
        else if(mark == 40)
        {
            System.out.println("Just pass");
        }
            }
    }

