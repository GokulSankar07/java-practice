import java.util.Scanner;
public class switchCase3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch  = sc.next().charAt(0);

    switch(ch){
        case 'a':
        case 'e':
        case 'i':
        case 'o':
        case 'u':

        System.err.println("Vowel");
        break;
        default:
        System.err.println("Consonant");
    }

    }
}

// another method 
//    switch(ch){
  /*   case 'a','e','i','o','u':

    System.err.println("Vowel");
    break;
    default:
    System.err.println("Consonant"); */