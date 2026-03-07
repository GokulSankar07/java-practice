import java.util.Scanner;
public class InputArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        // Normal input statement in array
        //arr[0]= sc.nextInt();
        //arr[1]= sc.nextInt();

        // without knowing the length of an array 
    for(int i=0; i<arr.length; i++)
    {
        arr[i]=sc.nextInt();
    }
    System.out.println(arr[0]);
    System.out.println(arr[4]);

    for(int i=0; i<arr.length; i++)

    {
        System.out.println("At index = " +i+" value="+arr[i]);
    }
    }
 
}
