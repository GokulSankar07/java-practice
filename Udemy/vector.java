import java.util.Vector;
public class vector {
    public static void main(String[] args) { 
    Vector<Integer> numVector = new Vector<>();
 numVector.add(10);
 numVector.add(20);
 numVector.add(30);
 numVector.add(40);
 numVector.add(50);

 System.out.println("The size of the vector:"+numVector.size());

 System.out.println("Number:" + numVector);

 for(Integer num:numVector)
 {
    System.out.println(num);
 }

 numVector.add(3,100);
 System.out.println("Number :" + numVector);
    }
}
