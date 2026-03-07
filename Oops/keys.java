class p1{
   char gender = 'M';
   int exp= 30;
   void print1(){
      String str1 = "class 1";
      int age  = 32;
      System.out.println(str1);
   }
}
class p2{
char gender;
int age;
int exp=40;
void print (char gender , int age ){
   this.gender=gender;
   this.age=age;
      }

}

public class keys {
   public static void main(String[] args) {   
     
      p2 P = new p2();
      P.print('M',63);
      System.out.println(P.gender);
      System.out.println(P.age);
   } 
}
