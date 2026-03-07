public class condition {
 public static void main(String[] args) {
     boolean bool1,bool2,res;
bool1 = true;
bool2 = false;

res= bool1 || bool2; // true when atleast one condition is true
System.out.println(res);


res = bool1 & bool2; // return true only when two condition are true
System.out.println(res);
 }
    

}
