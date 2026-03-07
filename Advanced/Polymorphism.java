class Area{
    void  value ( int a)
    {
       int x = a*a;
        System.out.println(x);
    }

    void value (int c , int d)
    {
       int  y = c*d;
        System.out.println(y);
    }
    void value (double e)
    {
       double z = Math.PI * e * e ;
        System.out.println(z);
    }
}
public class Polymorphism {
    public static void main(String[] args) {
        Area A = new Area();
        A.value (2);
        A.value(3 , 4);
        A.value(38.3);
    }
}
