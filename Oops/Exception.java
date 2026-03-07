public class Exception {
    public static void main(String[] args) {
        int a =5;
        int b=0;
try{ // block that we expect to error to happen
    System.out.println(a/b);

}
catch(ArithmeticException E){ // E is a object

    System.out.println("b is 0");
}
finally{
    System.out.println("Finally Block");
}    
        System.out.println("Hello");
    }
}
