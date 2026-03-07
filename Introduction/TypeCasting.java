//Type casting is chaning the data from one type to another

// There are two type of type casting 
// Widening type casting : Changeing  from smaller data type to larger data type(automatically done by java)
// Explicit type casting : changeing from larger data type to smaller data type(user defined)

//implicit type casting is done by the compiler itself 

//Explicit type casting 

public class TypeCasting {
    public static void main(String[] args) {
        long x = 100000000;
        int y = (byte) x;
        System.out.print(y);

    }
}