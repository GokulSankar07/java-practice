public class Recursion {
    public static void main(String[] args) {
        desending(10);
    }
public static void desending (int n){

if(n == 1)
{
System.out.println(1);
}
else{
    System.out.println(n);
    desending(n-1);
}
}
}
