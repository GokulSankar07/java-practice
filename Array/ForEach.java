
public class ForEach {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
for(int num:arr )
{
    System.out.println(num);
}
int key = 4;
boolean found=false;
// To check wheather the given number is present in the array
for(int num:arr){

   if( num == key)
   {
found=true;
break;
   }
}
   if(found)
   {
    System.out.println("Number found");
   }
   else
   {
    System.out.println("Number not found");
   }

    }
}
