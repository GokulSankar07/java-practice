public class Reverse {
    public static void main (String[]agrs)
    {
        int x= 101;
        int y = x;
        int rev =0;
        do
        {
            int digit = y % 10;
            rev = rev * 10 + digit;
            y = y / 10; 
        }
         while(y > 0);
         System.out.println("Reverse of " + x + " is " + rev);
    }
}
