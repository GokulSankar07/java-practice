public class DataType {
public static void main(String[] args) {
    String s = Integer.toString(10);
    System.out.println(s);

    String x = Integer.toBinaryString(15);
    System.out.println(x);

    int y = Integer.valueOf(x);
    System.out.println(y);

    int z = Integer.parseInt(x);
    System.out.println(z);

    String s1 = "Hello";
    System.out.println(s1.equals("Hello"));
    System.out.println(s1.charAt(1));
}
}
