// Give an integer N , generate and print an array containing square of all numbers from 1 to N

import java.util.Scanner;

public class exe3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n :");
        int n = sc.nextInt();
        int[] squareArray = new int[n]; 
        for(int i=0; i<n; i++)
        {
              squareArray[i] =(i+1)*(i+1);
        }
        System.out.println("Array of Squares");

        for(int i=0; i<n; i++)
        {
System.out.println(squareArray[i]+"");
        }
        System.out.println();
    }
}
