//logical short circuit AND - &&
//This will return the result false when the first condition is false 
public class AND2 {
    public static void main(String[] args) {
        
        int age = 14;
    String citizenship = "Indian ";

    if(age >= 18 && citizenship =="Indian") 
    {
        System.err.println("Eligible");
    }
    else
    {
        System.err.println("Not Eligible");
    }
    }
}
