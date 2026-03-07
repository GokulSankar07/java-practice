import java.util.Scanner;
public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int[] arr = new int[n]; // array length
        int i;
        int ans;
        for( i=0; i<n; i++)
        {
            arr[i]=sc.nextInt(); // array input 
        }
        int key = sc.nextInt();
        ans = -1;

        for(i=0; i<n; i++)
        {
            if(arr[i] == key)
            {
            ans=i;
            break;
        }
        }
        System.out.println(ans);
    }
}
