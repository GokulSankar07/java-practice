public class Exception2 {
   static  void check(int age)
    {
        if(age<18)
        {
            throw new ArithmeticException("Age Invalid");
        }
    }
    public static void main(String[] args) {
        try {
           check(17) ;
        } 
        catch (ArithmeticException E) {
            System.out.println(E.getMessage());
        }
        System.out.println("Hello");
    }
    
}
