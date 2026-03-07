//Read two arrays from the user and generate a third array containing all the common element from first two
import java.util.ArrayList;
import java.util.Scanner;
public class exe2 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    // Get the size of the first array
    System.out.print("Enter the size of the first array: ");
    int n= sc.nextInt();
    
    System.out.println("Enter the elements of the first array:");
    int[] arr=new int[n]; // Getting a array as user input
    for(int i=0; i<n; i++)
    {
        arr[i]=sc.nextInt(); // printing the array received from the user 
    }

// Get the size of the second array
System.out.print("Enter the size of the Second array: ");
    int n1= sc.nextInt();
    
    int[] arr1=new int[n1];
    System.out.println("Enter the elements of the first array:");
    for(int i=0; i<n1; i++)
    {
arr1[i]=sc.nextInt();
    }
    ArrayList<Integer> commonElements = new ArrayList<>();
for(int i=0; i<n; i++){
for(int j=0; j<n1; j++){
    if (arr[i] == arr1[j]){
        commonElements.add(arr[i]);
        break;
    }
}
}
System.out.println("Common elements:");
for (int element : commonElements) {
    System.out.print(element + " ");
}
System.out.println();
}
}
